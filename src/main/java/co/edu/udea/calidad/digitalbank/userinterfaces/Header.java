package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class Header {

    public static final Target LBL_ROLE = Target.the("role of the signed in user").located(By.id("usuario-rol"));

    /** Menu options: MENU_OPTION.of("retirar"), "transferir", "depositos", "mis-cuentas"... */
    public static final Target MENU_OPTION = Target.the("menu option {0}").locatedBy("#menu-{0}");

    private Header() {
    }
}
