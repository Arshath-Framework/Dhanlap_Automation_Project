package runners;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import java.io.File;

@CucumberOptions(
    features = "src/test/java/features/ExistingcheckEligibility.feature",
    glue = "stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-html-report",
        "json:target/cucumber.json",
        "testng:target/testng-results.xml"
    },
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }

    @BeforeSuite
    public void setupReportFolder() {
        // Create screenshots folder under project directory
        String screenshotsDir = System.getProperty("user.dir") + File.separator + "screenshots";
        new File(screenshotsDir).mkdirs();
        System.out.println("*** Test Execution started ***. Screenshot folder created at: " + screenshotsDir);
    }

    @AfterSuite
    public void reportDone() {
        System.out.println("*** Test Execution Finished ***. Reports generated in: " + System.getProperty("user.dir") + "/target/");
    }
}
