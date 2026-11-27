package co.edu.udea.calidad.digitalbank.interactions;

import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import co.edu.udea.calidad.digitalbank.utils.Wait;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.AccountSelector.BTN_FIND_CLIENT;
import static co.edu.udea.calidad.digitalbank.userinterfaces.AccountSelector.LST_ACCOUNT;
import static co.edu.udea.calidad.digitalbank.userinterfaces.AccountSelector.LST_DOCUMENT_TYPE;
import static co.edu.udea.calidad.digitalbank.userinterfaces.AccountSelector.TXT_DOCUMENT_NUMBER;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** A client picks one of his accounts; the administrator and the cashier first find the holder by document. */
public class SelectAccount implements Interaction {

    private final Account account;
    private final String screen;

    public SelectAccount(Account account, String screen) {
        this.account = account;
        this.screen = screen;
    }

    public static SelectAccount theAccount(Account account, String screen) {
        return Tasks.instrumented(SelectAccount.class, account, screen);
    }

    @Override
    @Step("{0} selects the account #account")
    public <T extends Actor> void performAs(T actor) {
        boolean isStaff = actor.recall(MemoryKeys.CLIENT) == null;
        if (isStaff) {
            actor.attemptsTo(
                    SelectFromOptions.byValue(account.holder().documentType()).from(LST_DOCUMENT_TYPE.of(screen)),
                    Enter.theValue(account.holder().documentNumber()).into(TXT_DOCUMENT_NUMBER.of(screen)),
                    Click.on(BTN_FIND_CLIENT.of(screen)));
        }
        actor.attemptsTo(
                WaitUntil.the(LST_ACCOUNT.of(screen), isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds(),
                SelectFromOptions.byValue(account.number()).from(LST_ACCOUNT.of(screen)));
        Wait.aLittleBitTime();
    }
}
