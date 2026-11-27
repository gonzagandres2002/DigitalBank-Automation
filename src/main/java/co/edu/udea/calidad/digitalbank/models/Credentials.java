package co.edu.udea.calidad.digitalbank.models;

public record Credentials(String email, String password) {

    /** The password never goes to the logs or the report. */
    @Override
    public String toString() {
        return email;
    }
}
