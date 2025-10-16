package runner;



import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/features/SampleTest.feature"}, // path to your feature file
        glue = {"src/test/java/stepDefinitions/SampleStepDefinition.java"},                               // package containing StepDefinition.java and Hooks.java
        plugin = {
                "pretty", 
                "html:target/cucumber-reports/UI-Test-Report.html",
                "json:target/cucumber-reports/UI-Test-Report.json"
        },
        monochrome = true
)
public class SampleRunner extends AbstractTestNGCucumberTests {
    // This class will run your UI-Test.feature using TestNG
}

