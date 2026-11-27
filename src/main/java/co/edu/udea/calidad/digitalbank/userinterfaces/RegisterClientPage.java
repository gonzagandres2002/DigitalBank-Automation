package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class RegisterClientPage {

    public static final Target LST_DOCUMENT_TYPE = Target.the("document type").located(By.id("registro-tipo-documento"));
    public static final Target TXT_DOCUMENT_NUMBER = Target.the("document number").located(By.id("registro-numero-documento"));
    public static final Target TXT_FIRST_NAME = Target.the("first names").located(By.id("registro-nombres"));
    public static final Target TXT_LAST_NAME = Target.the("last names").located(By.id("registro-apellidos"));
    public static final Target TXT_BIRTH_DATE = Target.the("birth date").located(By.id("registro-fecha-nacimiento"));
    public static final Target TXT_PHONE = Target.the("phone").located(By.id("registro-telefono"));
    public static final Target TXT_EMAIL = Target.the("email").located(By.id("registro-email"));
    public static final Target TXT_PASSWORD = Target.the("password").located(By.id("registro-password"));
    public static final Target BTN_REGISTER = Target.the("Registrar button").located(By.id("registro-enviar"));
    public static final Target RESULT = Target.the("registered client").located(By.id("resultado-registro"));

    private RegisterClientPage() {
    }
}
