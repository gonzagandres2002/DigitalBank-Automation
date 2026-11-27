package co.edu.udea.calidad.digitalbank.utils;

import co.edu.udea.calidad.digitalbank.models.Client;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Creates a new client on every run (unique document, phone, email and password), so every scenario
 * prepares its own data and can be repeated without cleaning the database (FIRST: Independent, Repeatable).
 */
public final class ClientFactory {

    private ClientFactory() {
    }

    public static Client newClient(String firstName) {
        String suffix = Long.toString(System.currentTimeMillis()).substring(5) + digits(3);
        String email = (firstName + "." + suffix + "@correo.test").toLowerCase(Locale.ROOT);
        return new Client("CC", "9" + digits(9), firstName, "Prueba", "1995-05-10",
                "3" + digits(9), email, "Clave#" + digits(4));
    }

    private static String digits(int count) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < count; i++) {
            text.append(ThreadLocalRandom.current().nextInt(10));
        }
        return text.toString();
    }
}
