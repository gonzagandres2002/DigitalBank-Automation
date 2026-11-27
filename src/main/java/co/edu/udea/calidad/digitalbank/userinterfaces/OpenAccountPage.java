package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class OpenAccountPage {

    public static final Target LST_DOCUMENT_TYPE = Target.the("document type").located(By.id("abrir-cuenta-tipo-documento"));
    public static final Target TXT_DOCUMENT_NUMBER = Target.the("document number").located(By.id("abrir-cuenta-numero-documento"));
    public static final Target LST_ACCOUNT_TYPE = Target.the("account type").located(By.id("abrir-cuenta-tipo-cuenta"));
    public static final Target TXT_OPENING_AMOUNT = Target.the("opening amount").located(By.id("abrir-cuenta-monto"));
    public static final Target BTN_OPEN = Target.the("Abrir cuenta button").located(By.id("abrir-cuenta-enviar"));
    public static final Target LBL_ACCOUNT_NUMBER = Target.the("number of the new account").located(By.id("apertura-numero-cuenta"));

    private OpenAccountPage() {
    }
}
