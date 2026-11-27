package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginPage {

    public static final Target TXT_EMAIL = Target.the("email field").located(By.id("login-email"));
    public static final Target TXT_PASSWORD = Target.the("password field").located(By.id("login-password"));
    public static final Target BTN_SIGN_IN = Target.the("Ingresar button").located(By.id("login-ingresar"));

    private LoginPage() {
    }
}
