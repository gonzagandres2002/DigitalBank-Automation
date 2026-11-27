package co.edu.udea.calidad.digitalbank.interactions;

import co.edu.udea.calidad.digitalbank.utils.Wait;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static co.edu.udea.calidad.digitalbank.userinterfaces.Header.MENU_OPTION;

public class GoTo implements Interaction {

    private final String option;

    public GoTo(String option) {
        this.option = option;
    }

    public static GoTo theMenuOption(String option) {
        return Tasks.instrumented(GoTo.class, option);
    }

    @Override
    @Step("{0} opens the menu option #option")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(MENU_OPTION.of(option)));
        Wait.aLittleBitTime();
    }
}
