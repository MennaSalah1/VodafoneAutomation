package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;

@Listeners({AllureTestNg.class})

@CucumberOptions(
        features = "src/test/java/Tests/Features",
        glue = {"Tests.StepDefinition", "Tests.Hooks"},
        plugin = {
                "pretty",
                "html:target/CucumberReport.html",
                "json:target/CucumberReport.json",

                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {
}