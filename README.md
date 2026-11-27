# Digital Bank: pruebas E2E con Screenplay

Pruebas de extremo a extremo del frontend de Digital Bank ([DigitalBank-Frontend](https://github.com/Jonathanmg1415/DigitalBank-Frontend)), que consume las APIs de [DigitalBank-Backend](https://github.com/DubanLopezS/DigitalBank-Backend).

Curso Calidad de Software, Universidad de Antioquia, 2026-2.

**Tecnologías:** Java 17, Gradle 7.6.4 (wrapper), Serenity BDD 4.1 con Screenplay y Cucumber, Chrome.
La estructura se generó con el scaffold `io.github.jumosqu12.screenplayarchitecture`.

## Escenarios

Un solo feature: [`digital_bank_e2e.feature`](src/test/resources/features/e2e/digital_bank_e2e.feature). Todo se hace desde la interfaz, como lo haría un usuario. Cada escenario crea sus propios datos: el administrador registra al cliente, el cliente abre su cuenta y el cajero deposita.

| Escenario | Tipo | Qué valida |
|---|---|---|
| El dinero entra, sale y se mueve a otro cliente | Camino feliz | Retiro y transferencia; el historial y los saldos de los dos clientes |
| Un retiro que rompe una regla se rechaza (2 ejemplos) | Excepcional | «Saldo insuficiente» y «Monto inválido»; el saldo no cambia |
| Una cuenta bloqueada no puede retirar | Alterno | El administrador bloquea; el retiro se rechaza con «Cuenta no disponible» |

Actores: Ana y Luis (clientes), el administrador y el cajero. Cada uno usa su propio navegador.

## Estructura

```text
src/main/java/co/edu/udea/calidad/digitalbank/
  tasks/           Acciones de negocio: SignIn, RegisterClient, OpenSavingsAccount, Deposit, Withdraw,
                   Transfer, BlockAccount, CheckMovements, CheckMyAccounts
  interactions/    El detalle: Authenticate, SelectAccount, Submit, GoTo, TypeDate, EnterSecretly
  questions/       TheErrorMessage (String), TheAvailableBalance (BigDecimal), TheMovements (Boolean)
  userinterfaces/  Targets por id, CSS (data-testid) y XPath
  models/          Client, Account, Credentials
  utils/           ClientFactory, InternalUsers, Settings, Money, MemoryKeys, Wait
  exceptions/      UnexpectedBalanceError
src/test/java/.../
  runners/         DigitalBankRunner
  stepdefinitions/ DigitalBankStepDefinitions y Cast (actores)
```

## Ambiente local

Los tres repositorios deben estar en la misma carpeta. Los scripts levantan PostgreSQL (puerto 55433, con SSL), las tres APIs (8081, 8082, 8083), crean el ADMIN y el CAJERO, y levantan el frontend (5173).

| Sistema | Iniciar | Detener |
|---|---|---|
| Windows (PowerShell) | `.\ambiente-local\iniciar.ps1` | `.\ambiente-local\detener.ps1` |
| macOS | `./ambiente-local/iniciar.sh` | `./ambiente-local/detener.sh` |

Requisitos: JDK 21 (backend), JDK 17 (pruebas), PostgreSQL y Node.js 20 o superior. Agregue `-Compilar` (Windows) o `--compilar` (macOS) después de cambiar de rama en el backend.

Copie `usuarios.example.properties` como `usuarios.local.properties` (no se sube a GitHub) con las credenciales del ADMIN y el CAJERO.

## Ejecución

Con el ambiente arriba y Java 17:

```bash
gradlew clean test aggregate                                       # con pausas de 1 s para exponer
gradlew clean test aggregate -Dstep.pause=0 -Dheadless.mode=true   # rápido y sin ventanas
```

En macOS, si el archivo no tiene permiso de ejecución, use `sh gradlew ...`.

El reporte queda en `target/site/serenity/index.html`.
