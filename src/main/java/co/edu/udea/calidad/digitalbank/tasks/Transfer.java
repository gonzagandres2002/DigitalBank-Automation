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

import static co.edu.udea.calidad.digitalbank.userinterfaces.OperationsPage.*;

/** The client transfers money from his account to another one. */
public class Transfer implements Task {

    private final String amount;
    private final Account destination;
    private final String description;

    public Transfer(String amount, Account destination, String description) {
        this.amount = amount;
        this.destination = destination;
        this.description = description;
    }

    public static Transfer theAmount(String amount, Account destination, String description) {
        return Tasks.instrumented(Transfer.class, amount, destination, description);
    }

    @Override
    @Step("{0} transfers #amount to the account #destination")
    public <T extends Actor> void performAs(T actor) {
        Account origin = actor.recall(MemoryKeys.ACCOUNT);
        actor.attemptsTo(
                GoTo.theMenuOption("transferir"),
                SelectAccount.theAccount(origin, "transferencia"),
                Enter.theValue(destination.number()).into(TXT_DESTINATION),
                Enter.theValue(amount).into(TXT_TRANSFER_AMOUNT),
                Enter.theValue(description).into(TXT_DESCRIPTION),
                Submit.with(BTN_TRANSFER));
    }
}
