package co.edu.udea.calidad.digitalbank.exceptions;

/** Functional failure: the account does not have the balance the scenario expects. */
public class UnexpectedBalanceError extends AssertionError {

    public static final String MESSAGE = "The available balance of the account is not the expected one";

    public UnexpectedBalanceError(String message, Throwable cause) {
        super(message, cause);
    }
}
