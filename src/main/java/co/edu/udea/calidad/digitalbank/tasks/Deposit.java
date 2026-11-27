package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.SelectAccount;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.models.Account;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.BTN_DEPOSIT;
import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.LST_DEPOSIT_SOURCE;
import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.TXT_DEPOSIT_AMOUNT;

/** The cashier deposits cash into a client account. */
public class Deposit implements Task {

    private final String amount;
    private final Account account;

    public Deposit(String amount, Account account) {
        this.amount = amount;
        this.account = account;
    }

    public static Deposit inCash(String amount, Account account) {
        return Tasks.instrumented(Deposit.class, amount, account);
    }

    @Override
    @Step("{0} deposits #amount in cash into the account #account")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                GoTo.theMenuOption("depositos"),
                SelectAccount.theAccount(account, "deposito"),
                Enter.theValue(amount).into(TXT_DEPOSIT_AMOUNT),
                SelectFromOptions.byValue("EFECTIVO").from(LST_DEPOSIT_SOURCE),
                Submit.with(BTN_DEPOSIT));
    }
}
