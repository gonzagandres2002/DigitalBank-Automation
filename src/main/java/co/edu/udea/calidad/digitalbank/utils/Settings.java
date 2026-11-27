package co.edu.udea.calidad.digitalbank.utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

/** Values from serenity.conf: the frontend URL (per environment) and how long to wait for the backend. */
public final class Settings {

    private Settings() {
    }

    public static String baseUrl() {
        String url = System.getProperty("webdriver.base.url");
        if (url == null || url.isBlank()) {
            url = EnvironmentSpecificConfiguration.from(variables()).getProperty("webdriver.base.url");
        }
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public static int responseTimeoutSeconds() {
        return variables().getPropertyAsInteger("digitalbank.respuesta.timeout", 90);
    }

    private static EnvironmentVariables variables() {
        return SystemEnvironmentVariables.currentEnvironmentVariables();
    }
}
