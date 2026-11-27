package co.edu.udea.calidad.digitalbank.stepdefinitions;

import co.edu.udea.calidad.digitalbank.models.Credentials;
import co.edu.udea.calidad.digitalbank.tasks.SignIn;
import co.edu.udea.calidad.digitalbank.utils.InternalUsers;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

/** The actors of the scenarios. Each one has his own browser and signs in the first time he acts. */
final class Cast {

    private Cast() {
    }

    static Actor called(String name) {
        return switch (name) {
            case "the administrator" -> withCredentials("Administrator", InternalUsers.administrator());
            case "the cashier" -> withCredentials("Cashier", InternalUsers.cashier());
            default -> OnStage.theActorCalled(name);
        };
    }

    static Actor signedIn(Actor actor) {
        if (actor.recall(MemoryKeys.SIGNED_IN) == null) {
            actor.attemptsTo(SignIn.withTheCredentials(actor.recall(MemoryKeys.CREDENTIALS)));
            actor.remember(MemoryKeys.SIGNED_IN, true);
        }
        return actor;
    }

    private static Actor withCredentials(String name, Credentials credentials) {
        Actor actor = OnStage.theActorCalled(name);
        actor.remember(MemoryKeys.CREDENTIALS, credentials);
        return actor;
    }
}
