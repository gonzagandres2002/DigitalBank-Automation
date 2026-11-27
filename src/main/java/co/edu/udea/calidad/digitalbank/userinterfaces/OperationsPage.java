package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** Screens that move money or change an account: deposit, withdrawal, transfer and account status. */
public final class OperationsPage {

    public static final Target TXT_DEPOSIT_AMOUNT = Target.the("deposit amount").located(By.id("deposito-monto"));
    public static final Target LST_DEPOSIT_SOURCE = Target.the("deposit source").located(By.id("deposito-origen"));
    public static final Target BTN_DEPOSIT = Target.the("Depositar button").located(By.id("deposito-enviar"));

    public static final Target TXT_WITHDRAWAL_AMOUNT = Target.the("withdrawal amount").located(By.id("retiro-monto"));
    public static final Target BTN_WITHDRAW = Target.the("Retirar button").located(By.id("retiro-enviar"));

    public static final Target TXT_DESTINATION = Target.the("destination account").located(By.id("transferencia-destino"));
    public static final Target TXT_TRANSFER_AMOUNT = Target.the("transfer amount").located(By.id("transferencia-monto"));
    public static final Target TXT_DESCRIPTION = Target.the("description").located(By.id("transferencia-descripcion"));
    public static final Target BTN_TRANSFER = Target.the("Transferir button").located(By.id("transferencia-enviar"));

    /** ACTION.of("bloquear"), "desbloquear" or "cerrar" */
    public static final Target RDB_ACTION = Target.the("action {0}").locatedBy("#estado-cuenta-accion-{0}");
    public static final Target TXT_REASON = Target.the("reason").located(By.id("estado-cuenta-motivo"));
    public static final Target BTN_CHANGE_STATUS = Target.the("Confirmar button").located(By.id("estado-cuenta-enviar"));

    private OperationsPage() {
    }
}
