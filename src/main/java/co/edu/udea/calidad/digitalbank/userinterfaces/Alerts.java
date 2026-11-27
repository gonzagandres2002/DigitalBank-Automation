package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public final class Alerts {

    /** Error sent by the backend and shown as is (for example "Saldo insuficiente"). */
    public static final Target LBL_ERROR = Target.the("error message")
            .locatedBy("//*[@data-testid='alerta-error']");

    /** Anything the application shows when an operation ends: success, error or a field validation. */
    public static final Target ANY_RESPONSE = Target.the("response of the operation")
            .locatedBy("[data-testid='alerta-exito'], [data-testid='alerta-error'], small.campo-error, #login-error");

    private Alerts() {
    }
}
