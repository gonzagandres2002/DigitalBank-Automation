package co.edu.udea.calidad.digitalbank.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;

/** Types a password without writing it in the Serenity report, as Enter.theValue(...) would. */
public class EnterSecretly implements Interaction {

    private final String secret;
    private final Target field;

    public EnterSecretly(String secret, Target field) {
        this.secret = secret;
        this.field = field;
    }

    public static EnterSecretly thePassword(String secret, Target field) {
        return Tasks.instrumented(EnterSecretly.class, secret, field);
    }

    @Override
    @Step("{0} types a protected value (******) into the #field")
    public <T extends Actor> void performAs(T actor) {
        field.resolveFor(actor).clear();
        field.resolveFor(actor).sendKeys(secret);
    }
}
