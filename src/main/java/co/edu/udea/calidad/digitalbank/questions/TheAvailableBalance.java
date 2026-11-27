package co.edu.udea.calidad.digitalbank.questions;

import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.utils.Money;
import co.edu.udea.calidad.digitalbank.utils.Settings;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;

import static co.edu.udea.calidad.digitalbank.userinterfaces.ReportsPage.LBL_AVAILABLE_BALANCE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Returns the available balance shown in "Mis cuentas"; the step definition compares it. */
public class TheAvailableBalance implements Question<BigDecimal> {

    private final Account account;

    public TheAvailableBalance(Account account) {
        this.account = account;
    }

    public static TheAvailableBalance of(Account account) {
        return new TheAvailableBalance(account);
    }

    @Override
    public BigDecimal answeredBy(Actor actor) {
        actor.attemptsTo(WaitUntil.the(LBL_AVAILABLE_BALANCE.of(account.number()), isVisible())
                .forNoMoreThan(Settings.responseTimeoutSeconds()).seconds());
        return Money.fromScreen(Text.of(LBL_AVAILABLE_BALANCE.of(account.number())).answeredBy(actor));
    }

    @Override
    public String toString() {
        return "the available balance of the account " + account;
    }
}
