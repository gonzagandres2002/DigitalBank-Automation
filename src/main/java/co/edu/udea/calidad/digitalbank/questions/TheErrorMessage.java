package co.edu.udea.calidad.digitalbank.questions;

import co.edu.udea.calidad.digitalbank.utils.Settings;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.edu.udea.calidad.digitalbank.userinterfaces.Alerts.LBL_ERROR;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Returns the text of the error; the step definition compares it. */
public class TheErrorMessage implements Question<String> {

    public static TheErrorMessage shown() {
        return new TheErrorMessage();
    }

    @Override
    public String answeredBy(Actor actor) {
        actor.attemptsTo(WaitUntil.the(LBL_ERROR, isVisible()).forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
        return Text.of(LBL_ERROR).answeredBy(actor).trim();
    }

    @Override
    public String toString() {
        return "the error message";
    }
}
