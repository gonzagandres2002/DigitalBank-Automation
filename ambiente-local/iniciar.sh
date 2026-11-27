#!/usr/bin/env bash
# Levanta el ambiente local completo de Digital Bank en macOS: PostgreSQL, las tres APIs y el frontend.
# Equivalente a iniciar.ps1 (Windows).
#
# Uso:
#   ./ambiente-local/iniciar.sh              # usa los .jar si ya existen
#   ./ambiente-local/iniciar.sh --compilar   # vuelve a compilar el backend (por ejemplo, tras cambiar de rama)
#   ./ambiente-local/iniciar.sh --sin-frontend
#
# Variables opcionales:
#   BACKEND_DIR   carpeta del backend (por defecto ../DigitalBank-Backend)
#   JAVA21_HOME   JDK 21 para el backend (por defecto el que encuentre /usr/libexec/java_home o Homebrew)
#   PG_BIN        programas de PostgreSQL (por defecto los de Homebrew postgresql@16)
#
# Requisitos (Homebrew): openjdk@21, postgresql@16, node. openssl ya viene con macOS.
set -euo pipefail

COMPILAR=0
SIN_FRONTEND=0
for arg in "$@"; do
  case "$arg" in
    --compilar) COMPILAR=1 ;;
    --sin-frontend) SIN_FRONTEND=1 ;;
    *) echo "Opción desconocida: $arg" >&2; exit 1 ;;
  esac
done

# ---------- Configuración ----------
AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
RAIZ="$(cd "$AQUI/../.." && pwd)"
BACKEND="${BACKEND_DIR:-$RAIZ/DigitalBank-Backend}"
FRONTEND="$RAIZ/DigitalBank-Frontend"
DATOS="$AQUI/datos"
LOGS="$AQUI/logs"
PGDATA_DIR="$DATOS/pgdata"
PUERTO_BD=55433
CLAVE_BD="pruebas_local"
SECRETO_JWT="secreto-local-solo-para-pruebas-automatizadas-2026"

# Usuarios internos del documento 03_Casos_de_Prueba_y_Gherkin (Sprint 2, sección 2).
CORREO_ADMIN="admin.qa@digitalbank.test";   CONTRASENA_ADMIN="Admin#2026"
CORREO_CAJERO="cajero.qa@digitalbank.test"; CONTRASENA_CAJERO="Cajero#2026"

APIS=("core-api:8082" "auth-api:8081" "reportes-api:8083")   # core-api primero: aplica las migraciones

paso() { printf '\n\033[36m==> %s\033[0m\n' "$1"; }
puerto_ocupado() { lsof -nP -iTCP:"$1" -sTCP:LISTEN >/dev/null 2>&1; }
esperar_texto() {   # archivo, patrón, segundos
  local limite=$((SECONDS + $3))
  while (( SECONDS < limite )); do
    if [[ -f "$1" ]] && grep -qE "$2" "$1"; then return 0; fi
    sleep 2
  done
  return 1
}

# ---------- Verificaciones ----------
paso "Verificando requisitos"
for repo in "$BACKEND" "$FRONTEND"; do
  [[ -d "$repo" ]] || { echo "No se encontró el repositorio $repo" >&2; exit 1; }
done
if [[ -z "${JAVA21_HOME:-}" ]]; then
  # Primero el de Homebrew: /usr/libexec/java_home -v 21 devuelve otra versión si el 21 no está
  # registrado en el sistema (pasa con el openjdk@21 de Homebrew).
  JAVA21_HOME="$(brew --prefix openjdk@21 2>/dev/null)/libexec/openjdk.jdk/Contents/Home"
  [[ -x "$JAVA21_HOME/bin/java" ]] || JAVA21_HOME="$(/usr/libexec/java_home -v 21 2>/dev/null || true)"
fi
[[ -x "$JAVA21_HOME/bin/java" ]] && "$JAVA21_HOME/bin/java" -version 2>&1 | head -1 | grep -q '"21\.' \
  || { echo "No se encontró un JDK 21 (brew install openjdk@21) o JAVA21_HOME no es un JDK 21" >&2; exit 1; }
PG_BIN="${PG_BIN:-$(brew --prefix postgresql@16 2>/dev/null)/bin}"
[[ -x "$PG_BIN/initdb" ]] || { echo "No se encontró PostgreSQL (brew install postgresql@16)" >&2; exit 1; }
mkdir -p "$DATOS" "$LOGS"
RAMA="$(git -C "$BACKEND" rev-parse --abbrev-ref HEAD)"
echo "Backend:    $BACKEND"
echo "Rama:       $RAMA"
echo "JDK 21:     $JAVA21_HOME"
echo "PostgreSQL: $PG_BIN"

# ---------- 1. Compilar el backend ----------
faltan_jars=0
for api in "${APIS[@]}"; do
  modulo="${api%%:*}"
  [[ -f "$BACKEND/$modulo/target/$modulo-0.0.1-SNAPSHOT.jar" ]] || faltan_jars=1
done
if (( COMPILAR || faltan_jars )); then
  paso "Compilando el backend (rama $RAMA). La primera vez descarga dependencias y tarda varios minutos"
  # Configuración de Maven propia: no usa el mirror que pueda tener el settings.xml del usuario.
  JAVA_HOME="$JAVA21_HOME" "$BACKEND/mvnw" -q -B -f "$BACKEND/pom.xml" \
    -s "$AQUI/maven-settings.xml" clean package -Dmaven.test.skip=true
else
  echo "Los .jar ya existen; se usan tal cual (use --compilar después de cambiar de rama)."
fi

# ---------- 2. PostgreSQL ----------
paso "Base de datos PostgreSQL en el puerto $PUERTO_BD"
if [[ ! -f "$PGDATA_DIR/PG_VERSION" ]]; then
  echo "Creando el clúster (solo la primera vez)"
  archivo_clave="$DATOS/clave-bd.txt"
  printf '%s' "$CLAVE_BD" > "$archivo_clave"
  "$PG_BIN/initdb" -D "$PGDATA_DIR" -U postgres --pwfile="$archivo_clave" -A scram-sha-256 -E UTF8 --locale=C >/dev/null
  rm -f "$archivo_clave"
fi
# El backend exige sslmode=require: certificado autofirmado solo para este ambiente.
if [[ ! -f "$PGDATA_DIR/server.crt" ]]; then
  openssl req -new -x509 -days 3650 -nodes -subj '/CN=localhost' \
    -keyout "$PGDATA_DIR/server.key" -out "$PGDATA_DIR/server.crt" >/dev/null 2>&1
  chmod 600 "$PGDATA_DIR/server.key"
fi
if ! grep -q "^port = $PUERTO_BD" "$PGDATA_DIR/postgresql.conf"; then
  printf "\nport = %s\nssl = on\nlisten_addresses = 'localhost'\n" "$PUERTO_BD" >> "$PGDATA_DIR/postgresql.conf"
fi
if ! "$PG_BIN/pg_isready" -h localhost -p "$PUERTO_BD" -q; then
  # Sin redirigir también stderr, el servidor hereda la terminal y un "iniciar.sh | algo" nunca termina.
  "$PG_BIN/pg_ctl" -D "$PGDATA_DIR" -l "$LOGS/postgresql.log" start >/dev/null 2>&1
  for _ in $(seq 60); do
    "$PG_BIN/pg_isready" -h localhost -p "$PUERTO_BD" -q && break
    sleep 1
  done
  "$PG_BIN/pg_isready" -h localhost -p "$PUERTO_BD" -q || { echo "PostgreSQL no arrancó. Revise $LOGS/postgresql.log" >&2; exit 1; }
fi
echo "PostgreSQL listo."

# ---------- 3. APIs ----------
export DB_HOST=localhost DB_PORT="$PUERTO_BD" DB_NAME=postgres
export DB_USERNAME=postgres DB_PASSWORD="$CLAVE_BD" JWT_SECRET="$SECRETO_JWT"
for api in "${APIS[@]}"; do
  modulo="${api%%:*}"; puerto="${api##*:}"
  paso "$modulo en el puerto $puerto"
  if puerto_ocupado "$puerto"; then echo "Ya está corriendo."; continue; fi
  log="$LOGS/$modulo.log"
  : > "$log"
  PORT="$puerto" nohup "$JAVA21_HOME/bin/java" -Xmx400m -jar \
    "$BACKEND/$modulo/target/$modulo-0.0.1-SNAPSHOT.jar" > "$log" 2> "$LOGS/$modulo.err.log" &
  echo $! > "$DATOS/$modulo.pid"
  esperar_texto "$log" 'Started [A-Za-z]+Application' 150 \
    || { echo "$modulo no arrancó. Revise $log y $LOGS/$modulo.err.log" >&2; exit 1; }
  echo "Lista."
done

# ---------- 4. Usuarios internos ----------
paso "Usuarios ADMIN y CAJERO"
sed -e "s/<CORREO_ADMIN>/$CORREO_ADMIN/g" -e "s/<CONTRASENA_ADMIN>/$CONTRASENA_ADMIN/g" \
    -e "s/<CORREO_CAJERO>/$CORREO_CAJERO/g" -e "s/<CONTRASENA_CAJERO>/$CONTRASENA_CAJERO/g" \
    "$BACKEND/docs/scripts/crear-usuarios-internos.sql" \
  | PGPASSWORD="$CLAVE_BD" "$PG_BIN/psql" -h localhost -p "$PUERTO_BD" -U postgres -q -v ON_ERROR_STOP=1 >/dev/null
echo "Creados (si ya existían, se dejan como estaban)."

# ---------- 5. Frontend ----------
if (( ! SIN_FRONTEND )); then
  paso "Frontend en http://localhost:5173"
  printf 'AUTH_API_URL=http://localhost:8081\nCORE_API_URL=http://localhost:8082\nREPORTES_API_URL=http://localhost:8083\n' \
    > "$FRONTEND/.env.local"
  if puerto_ocupado 5173; then
    echo "Ya está corriendo (si se inició antes de este script, reinícielo para que tome .env.local)."
  else
    if [[ ! -d "$FRONTEND/node_modules" ]]; then
      echo "Instalando dependencias (npm install)"
      (cd "$FRONTEND" && npm install --no-audit --no-fund >/dev/null)
    fi
    log="$LOGS/frontend.log"
    : > "$log"
    (cd "$FRONTEND" && nohup npm run dev > "$log" 2> "$LOGS/frontend.err.log" &
     echo $! > "$DATOS/frontend.pid")
    esperar_texto "$log" 'Local:' 60 || { echo "El frontend no arrancó. Revise $log" >&2; exit 1; }
    echo "Listo."
  fi
fi

# ---------- Resumen ----------
printf '\n\033[32mAmbiente local listo.\033[0m\n'
echo "  Frontend:      http://localhost:5173"
echo "  auth-api:      http://localhost:8081/swagger-ui.html"
echo "  core-api:      http://localhost:8082/swagger-ui.html"
echo "  reportes-api:  http://localhost:8083/swagger-ui.html"
echo "  PostgreSQL:    localhost:$PUERTO_BD (usuario postgres)"
echo "  Usuarios:      $CORREO_ADMIN / $CORREO_CAJERO (ver usuarios.local.properties)"
echo "  Registros:     $LOGS"
echo "  Para detener:  ./ambiente-local/detener.sh"
