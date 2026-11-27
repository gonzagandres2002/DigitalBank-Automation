package co.edu.udea.calidad.digitalbank.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/e2e/digital_bank_e2e.feature",
        glue = "co.edu.udea.calidad.digitalbank.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class DigitalBankRunner {
}
