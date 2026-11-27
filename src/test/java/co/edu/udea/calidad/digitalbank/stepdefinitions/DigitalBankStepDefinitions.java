package co.edu.udea.calidad.digitalbank.stepdefinitions;

import co.edu.udea.calidad.digitalbank.exceptions.UnexpectedBalanceError;
import co.edu.udea.calidad.digitalbank.models.Account;
import co.edu.udea.calidad.digitalbank.models.Client;
import co.edu.udea.calidad.digitalbank.questions.TheAvailableBalance;
import co.edu.udea.calidad.digitalbank.questions.TheErrorMessage;
import co.edu.udea.calidad.digitalbank.questions.TheMovements;
import co.edu.udea.calidad.digitalbank.tasks.BlockAccount;
import co.edu.udea.calidad.digitalbank.tasks.CheckMovements;
import co.edu.udea.calidad.digitalbank.tasks.CheckMyAccounts;
import co.edu.udea.calidad.digitalbank.tasks.Deposit;
import co.edu.udea.calidad.digitalbank.tasks.OpenSavingsAccount;
import co.edu.udea.calidad.digitalbank.tasks.RegisterClient;
import co.edu.udea.calidad.digitalbank.tasks.Transfer;
import co.edu.udea.calidad.digitalbank.tasks.Withdraw;
import co.edu.udea.calidad.digitalbank.utils.ClientFactory;
import co.edu.udea.calidad.digitalbank.utils.MemoryKeys;
import co.edu.udea.calidad.digitalbank.utils.Money;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static co.edu.udea.calidad.digitalbank.stepdefinitions.Cast.signedIn;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class DigitalBankStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void drawTheCurtain() {
        OnStage.drawTheCurtain();
    }

    @ParameterType("the administrator|the cashier|[A-Z][a-z]+")
    public Actor actor(String name) {
        return Cast.called(name);
    }

    @Given("{actor} is a client with a savings account funded with {string}")
    public void isAClientWithASavingsAccountFundedWith(Actor client, String amount) {
        Client data = ClientFactory.newClient(client.getName());
        signedIn(Cast.called("the administrator")).attemptsTo(RegisterClient.withTheData(data));

        client.remember(MemoryKeys.CLIENT, data);
        client.remember(MemoryKeys.CREDENTIALS, data.credentials());
        signedIn(client).attemptsTo(OpenSavingsAccount.withNoInitialDeposit());

        if (Money.of(amount).signum() > 0) {
            signedIn(Cast.called("the cashier")).attemptsTo(Deposit.inCash(amount, accountOf(client)));
        }
    }

    @Given("{actor} blocked the account of {actor} with the reason {string}")
    public void blockedTheAccountOf(Actor administrator, Actor client, String reason) {
        signedIn(administrator).attemptsTo(BlockAccount.withTheReason(accountOf(client), reason));
    }

    @When("{actor} withdraws {string}")
    public void withdraws(Actor client, String amount) {
        signedIn(client).attemptsTo(Withdraw.theAmount(amount));
    }

    @When("{actor} transfers {string} to the account of {actor} with the description {string}")
    public void transfersToTheAccountOf(Actor client, String amount, Actor destination, String description) {
        signedIn(client).attemptsTo(Transfer.theAmount(amount, accountOf(destination), description));
    }

    @Then("{actor} should see the error {string}")
    public void shouldSeeTheError(Actor actor, String error) {
        actor.should(seeThat(TheErrorMessage.shown(), equalTo(error)));
    }

    @Then("the movements of {actor} should be {string}")
    public void theMovementsShouldBe(Actor client, String movements) {
        signedIn(client).attemptsTo(CheckMovements.ofHisAccount());
        client.should(seeThat(TheMovements.areInThisOrder(movements), is(true)));
    }

    @Then("the available balance of {actor} should be {string}")
    public void theAvailableBalanceShouldBe(Actor client, String amount) {
        signedIn(client).attemptsTo(CheckMyAccounts.andTheirBalances());
        client.should(seeThat(TheAvailableBalance.of(accountOf(client)), equalTo(Money.of(amount)))
                .orComplainWith(UnexpectedBalanceError.class, UnexpectedBalanceError.MESSAGE));
    }

    private static Account accountOf(Actor client) {
        return client.recall(MemoryKeys.ACCOUNT);
    }
}
