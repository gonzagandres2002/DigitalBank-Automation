package co.edu.udea.calidad.digitalbank.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;

/**
 * Writes a date (yyyy-MM-dd) in an input type="date". Typing depends on the browser language, so
 * the value is set the way React expects it and an "input" event is fired.
 */
public class TypeDate implements Interaction {

    private static final String SCRIPT =
            "const setter = Object.getOwnPropertyDescriptor(HTMLInputElement.prototype, 'value').set;"
            + "setter.call(arguments[0], arguments[1]);"
            + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));";

    private final String date;
    private final Target field;

    public TypeDate(String date, Target field) {
        this.date = date;
        this.field = field;
    }

    public static TypeDate theValue(String date, Target field) {
        return Tasks.instrumented(TypeDate.class, date, field);
    }

    @Override
    @Step("{0} writes the date #date in the #field")
    public <T extends Actor> void performAs(T actor) {
        ((JavascriptExecutor) BrowseTheWeb.as(actor).getDriver())
                .executeScript(SCRIPT, field.resolveFor(actor), date);
    }
}
