package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** The client opens "Mis cuentas" to see the balance of his accounts. */
public class CheckMyAccounts implements Task {

    public static CheckMyAccounts andTheirBalances() {
        return Tasks.instrumented(CheckMyAccounts.class);
    }

    @Override
    @Step("{0} checks his accounts")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(GoTo.theMenuOption("mis-cuentas"));
    }
}
