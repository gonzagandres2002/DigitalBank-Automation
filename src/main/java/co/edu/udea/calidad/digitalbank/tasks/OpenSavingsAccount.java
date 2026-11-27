package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.models.Client;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.OpenAccountPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** The client opens a savings account with no money and remembers its number. */
public class OpenSavingsAccount implements Task {

    public static OpenSavingsAccount withNoInitialDeposit() {
        return Tasks.instrumented(OpenSavingsAccount.class);
    }

    @Override
    @Step("{0} opens a savings account")
    public <T extends Actor> void performAs(T actor) {
        Client client = actor.recall(MemoryKeys.CLIENT);
        actor.attemptsTo(
                GoTo.theMenuOption("abrir-cuenta"),
                SelectFromOptions.byValue(client.documentType()).from(LST_DOCUMENT_TYPE),
                Enter.theValue(client.documentNumber()).into(TXT_DOCUMENT_NUMBER),
                SelectFromOptions.byValue("AHORROS").from(LST_ACCOUNT_TYPE),
                Enter.theValue("0").into(TXT_OPENING_AMOUNT),
                Submit.with(BTN_OPEN),
                WaitUntil.the(LBL_ACCOUNT_NUMBER, isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
        String number = Text.of(LBL_ACCOUNT_NUMBER).answeredBy(actor).trim();
        actor.remember(MemoryKeys.ACCOUNT, new Account(client, number));
    }
}
