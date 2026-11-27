package co.edu.udea.calidad.digitalbank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.Arrays;
import java.util.List;

import static co.edu.udea.calidad.digitalbank.userinterfaces.ReportsPage.CELLS_MOVEMENT_TYPE;

/** Compares inside the question: true when the table lists exactly these movements, newest first. */
public class TheMovements implements Question<Boolean> {

    private final List<String> expected;

    public TheMovements(List<String> expected) {
        this.expected = expected;
    }

    public static TheMovements areInThisOrder(String commaSeparatedTypes) {
        return new TheMovements(Arrays.stream(commaSeparatedTypes.split(",")).map(String::trim).toList());
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        List<String> shown = CELLS_MOVEMENT_TYPE.resolveAllFor(actor).stream()
                .map(WebElementFacade::getText).map(String::trim).toList();
        return shown.equals(expected);
    }

    @Override
    public String toString() {
        return "whether the movements are " + expected;
    }
}
