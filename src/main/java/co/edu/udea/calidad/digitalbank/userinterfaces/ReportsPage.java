package co.edu.udea.calidad.digitalbank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/** "Mis cuentas" and "Movimientos". */
public final class ReportsPage {

    public static final Target LBL_AVAILABLE_BALANCE = Target.the("available balance of account {0}")
            .locatedBy("[data-testid='fila-cuenta-{0}'] [data-testid='cuenta-saldo-disponible']");

    public static final Target BTN_SEARCH_MOVEMENTS = Target.the("Consultar button").located(By.id("movimientos-consultar"));
    public static final Target TABLE_MOVEMENTS = Target.the("movements table").located(By.id("tabla-movimientos"));
    public static final Target CELLS_MOVEMENT_TYPE = Target.the("type of each movement")
            .locatedBy("//tr[starts-with(@data-testid,'fila-movimiento-')]/td[@data-testid='movimiento-tipo']");

    private ReportsPage() {
    }
}
