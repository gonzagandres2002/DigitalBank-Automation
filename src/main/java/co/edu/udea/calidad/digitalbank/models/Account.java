package co.edu.udea.calidad.digitalbank.models;

public record Account(Client holder, String number) {

    @Override
    public String toString() {
        return number;
    }
}
