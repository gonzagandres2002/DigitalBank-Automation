package co.edu.udea.calidad.digitalbank.models;

public record Client(String documentType, String documentNumber, String firstName, String lastName,
                     String birthDate, String phone, String email, String password) {

    public Credentials credentials() {
        return new Credentials(email, password);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
