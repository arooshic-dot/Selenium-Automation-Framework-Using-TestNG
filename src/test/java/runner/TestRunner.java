package runner;
import Listeners.TestListener;
import org.testng.annotations.Listeners;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import Listeners.RetryListener;
import Listeners.TestListener;

@Listeners({
        TestListener.class,
        RetryListener.class
})
@CucumberOptions(
        features = "src/test/resources/features/login.feature",
        glue = "StepDefinition",
        plugin = {"pretty"},
        tags = "@TextBox"
)
public class TestRunner extends AbstractTestNGCucumberTests {

}
