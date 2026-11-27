package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.EnterSecretly;
import co.edu.udea.calidad.digitalbank.interactions.GoTo;
import co.edu.udea.calidad.digitalbank.interactions.Submit;
import co.edu.udea.calidad.digitalbank.interactions.TypeDate;
import co.edu.udea.calidad.digitalbank.models.Client;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.RegisterClientPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegisterClient implements Task {

    private final Client client;

    public RegisterClient(Client client) {
        this.client = client;
    }

    public static RegisterClient withTheData(Client client) {
        return Tasks.instrumented(RegisterClient.class, client);
    }

    @Override
    @Step("{0} registers the client #client")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                GoTo.theMenuOption("registrar-cliente"),
                SelectFromOptions.byValue(client.documentType()).from(LST_DOCUMENT_TYPE),
                Enter.theValue(client.documentNumber()).into(TXT_DOCUMENT_NUMBER),
                Enter.theValue(client.firstName()).into(TXT_FIRST_NAME),
                Enter.theValue(client.lastName()).into(TXT_LAST_NAME),
                TypeDate.theValue(client.birthDate(), TXT_BIRTH_DATE),
                Enter.theValue(client.phone()).into(TXT_PHONE),
                Enter.theValue(client.email()).into(TXT_EMAIL),
                EnterSecretly.thePassword(client.password(), TXT_PASSWORD),
                Submit.with(BTN_REGISTER),
                WaitUntil.the(RESULT, isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
    }
}
