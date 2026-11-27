package co.edu.udea.calidad.digitalbank.interactions;

import co.edu.udea.calidad.digitalbank.utils.Settings;
import co.edu.udea.calidad.digitalbank.utils.Wait;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.StaleElementReferenceException;

import java.time.Duration;
import java.time.Instant;
import java.util.function.BooleanSupplier;

import static co.edu.udea.calidad.digitalbank.userinterfaces.Alerts.ANY_RESPONSE;

/**
 * Clicks a button and waits for the backend. While the frontend waits, the button has aria-busy="true";
 * the interaction waits for that state to start (or for an immediate response) and then to end.
 */
public class Submit implements Interaction {

    private static final Duration START_LIMIT = Duration.ofSeconds(3);

    private final Target button;

    public Submit(Target button) {
        this.button = button;
    }

    public static Submit with(Target button) {
        return Tasks.instrumented(Submit.class, button);
    }

    @Override
    @Step("{0} clicks the #button and waits for the response")
    public <T extends Actor> void performAs(T actor) {
        Wait.aLittleBitTime();
        actor.attemptsTo(Click.on(button));
        waitUntil(() -> isBusy(actor) || hasResponse(actor), START_LIMIT);
        waitUntil(() -> !isBusy(actor), Duration.ofSeconds(Settings.responseTimeoutSeconds()));
        Wait.aLittleBitTime();
    }

    private boolean isBusy(Actor actor) {
        return ignoringRedrawnElements(() -> button.resolveAllFor(actor).stream()
                .anyMatch(element -> "true".equals(element.getAttribute("aria-busy"))));
    }

    private boolean hasResponse(Actor actor) {
        return ignoringRedrawnElements(() -> ANY_RESPONSE.resolveAllFor(actor).stream()
                .anyMatch(WebElementFacade::isVisible));
    }

    /** React may remove or redraw the element between finding it and reading it (the login button disappears). */
    private static boolean ignoringRedrawnElements(BooleanSupplier check) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                return check.getAsBoolean();
            } catch (StaleElementReferenceException e) {
                // look for the element again
            }
        }
        return false;
    }

    private static void waitUntil(BooleanSupplier condition, Duration limit) {
        Instant end = Instant.now().plus(limit);
        while (Instant.now().isBefore(end) && !condition.getAsBoolean()) {
            Wait.aLittleBitTime(200);
        }
    }
}
