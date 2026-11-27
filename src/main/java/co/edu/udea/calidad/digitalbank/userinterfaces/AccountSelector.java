package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Account selector shared by several screens. {0} is the screen prefix: "retiro", "transferencia",
 * "deposito", "movimientos" or "estado-cuenta". ADMIN and CASHIER first find the client by document.
 */
public final class AccountSelector {

    public static final Target LST_ACCOUNT = Target.the("account list").locatedBy("#{0}-cuenta");
    public static final Target LST_DOCUMENT_TYPE = Target.the("document type").locatedBy("#{0}-buscar-tipo-documento");
    public static final Target TXT_DOCUMENT_NUMBER = Target.the("document number").locatedBy("#{0}-buscar-numero-documento");
    public static final Target BTN_FIND_CLIENT = Target.the("Buscar button").locatedBy("#{0}-buscar-cliente");

    private AccountSelector() {
    }
}
