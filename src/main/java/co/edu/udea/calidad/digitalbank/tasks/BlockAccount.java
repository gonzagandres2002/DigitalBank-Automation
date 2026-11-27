package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.SelectAccount;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.models.Account;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.*;

/** The administrator blocks a client account. */
public class BlockAccount implements Task {

    private final Account account;
    private final String reason;

    public BlockAccount(Account account, String reason) {
        this.account = account;
        this.reason = reason;
    }

    public static BlockAccount withTheReason(Account account, String reason) {
        return Tasks.instrumented(BlockAccount.class, account, reason);
    }

    @Override
    @Step("{0} blocks the account #account with the reason '#reason'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                GoTo.theMenuOption("estado-cuentas"),
                SelectAccount.theAccount(account, "estado-cuenta"),
                Click.on(RDB_ACTION.of("bloquear")),
                Enter.theValue(reason).into(TXT_REASON),
                Submit.with(BTN_CHANGE_STATUS));
    }
}
