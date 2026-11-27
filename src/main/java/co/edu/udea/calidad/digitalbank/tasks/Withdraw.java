package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.SelectAccount;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.BTN_WITHDRAW;
import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.TXT_WITHDRAWAL_AMOUNT;

/** The client withdraws money from his own account. */
public class Withdraw implements Task {

    private final String amount;

    public Withdraw(String amount) {
        this.amount = amount;
    }

    public static Withdraw theAmount(String amount) {
        return Tasks.instrumented(Withdraw.class, amount);
    }

    @Override
    @Step("{0} withdraws #amount from his account")
    public <T extends Actor> void performAs(T actor) {
        Account account = actor.recall(MemoryKeys.ACCOUNT);
        actor.attemptsTo(
                GoTo.theMenuOption("retirar"),
                SelectAccount.theAccount(account, "retiro"),
                Enter.theValue(amount).into(TXT_WITHDRAWAL_AMOUNT),
                Submit.with(BTN_WITHDRAW));
    }
}
