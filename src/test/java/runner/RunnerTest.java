package runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/features/API-Test.feature"},
        glue = {"stepDefinitions/StepDefinition"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/API-Test-Report.html",
                "json:target/cucumber-reports/API-Test-Report.json"
        },
        monochrome = true
)
public class RunnerTest extends AbstractTestNGCucumberTests {
    // This class runs the API-Test.feature using TestNG
}

