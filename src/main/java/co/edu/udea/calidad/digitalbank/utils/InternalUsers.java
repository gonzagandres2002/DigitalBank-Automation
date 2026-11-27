package co.edu.udea.calidad.digitalbank.utils;

import co.edu.udea.calidad.digitalbank.models.Credentials;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * ADMIN and CASHIER cannot be created from the application. Their credentials come from
 * -Dadmin.email=... or from usuarios.local.properties (ignored by git), never from the code.
 */
public final class InternalUsers {

    private static final Path FILE = Path.of("usuarios.local.properties");
    private static final Properties PROPERTIES = load();

    private InternalUsers() {
    }

    public static Credentials administrator() {
        return new Credentials(read("admin.email"), read("admin.password"));
    }

    public static Credentials cashier() {
        return new Credentials(read("cajero.email"), read("cajero.password"));
    }

    private static String read(String key) {
        String value = System.getProperty(key, PROPERTIES.getProperty(key, "")).trim();
        if (value.isEmpty()) {
            throw new IllegalStateException("Missing '" + key + "' in " + FILE + " (see usuarios.example.properties)");
        }
        return value;
    }

    private static Properties load() {
        Properties properties = new Properties();
        if (Files.exists(FILE)) {
            try (InputStream input = Files.newInputStream(FILE)) {
                properties.load(input);
            } catch (IOException e) {
                throw new IllegalStateException("Could not read " + FILE, e);
            }
        }
        return properties;
    }
}
