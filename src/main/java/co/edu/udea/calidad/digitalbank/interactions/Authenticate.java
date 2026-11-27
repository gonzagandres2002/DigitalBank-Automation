package co.edu.udea.calidad.digitalbank.interactions;

import co.edu.udea.calidad.digitalbank.models.Credentials;
import co.edu.udea.calidad.digitalbank.utils.Wait;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static co.edu.udea.calidad.digitalbank.userinterfaces.LoginPage.BTN_SIGN_IN;
import static co.edu.udea.calidad.digitalbank.userinterfaces.LoginPage.TXT_EMAIL;
import static co.edu.udea.calidad.digitalbank.userinterfaces.LoginPage.TXT_PASSWORD;

public class Authenticate implements Interaction {

    private final Credentials credentials;

    public Authenticate(Credentials credentials) {
        this.credentials = credentials;
    }

    public static Authenticate with(Credentials credentials) {
        return Tasks.instrumented(Authenticate.class, credentials);
    }

    @Override
    @Step("{0} authenticates as #credentials")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(credentials.email()).into(TXT_EMAIL));
        Wait.aLittleBitTime();
        actor.attemptsTo(
                EnterSecretly.thePassword(credentials.password(), TXT_PASSWORD),
                Submit.with(BTN_SIGN_IN));
    }
}
