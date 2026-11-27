package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.SelectAccount;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.ReportsPage.BTN_SEARCH_MOVEMENTS;
import static co.edu.udea.calidad.digitalbank.userinterfaces.ReportsPage.TABLE_MOVEMENTS;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** The client checks the movements of his account. */
public class CheckMovements implements Task {

    public static CheckMovements ofHisAccount() {
        return Tasks.instrumented(CheckMovements.class);
    }

    @Override
    @Step("{0} checks the movements of his account")
    public <T extends Actor> void performAs(T actor) {
        Account account = actor.recall(MemoryKeys.ACCOUNT);
        actor.attemptsTo(
                GoTo.theMenuOption("movimientos"),
                SelectAccount.theAccount(account, "movimientos"),
                Submit.with(BTN_SEARCH_MOVEMENTS),
                WaitUntil.the(TABLE_MOVEMENTS, isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
    }
}
