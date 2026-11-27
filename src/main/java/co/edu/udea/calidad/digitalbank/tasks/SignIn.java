package co.edu.udea.calidad.digitalbank.tasks;

import co.edu.udea.calidad.digitalbank.interactions.Authenticate;
import co.edu.udea.calidad.digitalbank.models.Credentials;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import co.edu.udea.calidad.digitalbank.utils.Wait;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.Header.LBL_ROLE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SignIn implements Task {

    private final Credentials credentials;

    public SignIn(Credentials credentials) {
        this.credentials = credentials;
    }

    public static SignIn withTheCredentials(Credentials credentials) {
        return Tasks.instrumented(SignIn.class, credentials);
    }

    @Override
    @Step("{0} signs in to Digital Bank as #credentials")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(Settings.baseUrl() + "/login"));
        Wait.aLittleBitTime();
        actor.attemptsTo(
                Authenticate.with(credentials),
                WaitUntil.the(LBL_ROLE, isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
    }
}
