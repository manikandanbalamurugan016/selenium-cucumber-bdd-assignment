package runner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/API-Test.feature"},
        glue = {"qumu"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/API-Test-Report.html",
                "json:target/cucumber-reports/API-Test-Report.json"
        },
        monochrome = true
)
public class RunnerTestapi extends AbstractTestNGCucumberTests {
    // This class runs the API-Test.feature using TestNG
}
