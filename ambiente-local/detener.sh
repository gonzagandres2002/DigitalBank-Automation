#!/usr/bin/env bash
# Detiene el ambiente local que levantó iniciar.sh: el frontend, las tres APIs y PostgreSQL.
# Equivalente a detener.ps1 (Windows). Los datos de la base se conservan.
#
# Uso:
#   ./ambiente-local/detener.sh
#   ./ambiente-local/detener.sh --borrar-datos   # además borra la base para empezar de cero
set -uo pipefail

AQUI="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DATOS="$AQUI/datos"
PGDATA_DIR="$DATOS/pgdata"
PG_BIN="${PG_BIN:-$(brew --prefix postgresql@16 2>/dev/null)/bin}"

for nombre in frontend reportes-api auth-api core-api; do
  archivo="$DATOS/$nombre.pid"
  [[ -f "$archivo" ]] || continue
  pid="$(tr -d '[:space:]' < "$archivo")"
  if kill -0 "$pid" 2>/dev/null; then
    pkill -TERM -P "$pid" 2>/dev/null   # procesos hijos (npm lanza a vite)
    kill -TERM "$pid" 2>/dev/null
    echo "$nombre detenido."
  fi
  rm -f "$archivo"
done
# vite puede quedar huérfano si npm terminó antes que él
if lsof -nP -iTCP:5173 -sTCP:LISTEN -t >/dev/null 2>&1; then
  kill -TERM $(lsof -nP -iTCP:5173 -sTCP:LISTEN -t) 2>/dev/null && echo "vite detenido."
fi

if [[ -f "$PGDATA_DIR/PG_VERSION" ]] && "$PG_BIN/pg_ctl" -D "$PGDATA_DIR" status >/dev/null 2>&1; then
  "$PG_BIN/pg_ctl" -D "$PGDATA_DIR" stop -m fast >/dev/null && echo "PostgreSQL detenido."
fi

if [[ "${1:-}" == "--borrar-datos" && -d "$PGDATA_DIR" ]]; then
  rm -rf "$PGDATA_DIR"
  echo "Base de datos local borrada."
fi
printf '\033[32mAmbiente local detenido.\033[0m\n'
