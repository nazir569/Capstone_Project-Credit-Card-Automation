package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import com.aventstack.extentreports.ExtentReports;
import utils.ExtentReportManager;

@CucumberOptions(
        features = "src/test/resources/features",   // ✅ Correct path
        glue = {"stepdefinitions"},                 // ✅ must match package name exactly
        plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber.json"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static ExtentReports extent;

    @BeforeSuite
    public void setUpReport() {
        // initialize report before suite
        extent = ExtentReportManager.getReportInstance();
        extent.createTest("NopCommerce Automation Suite Started")
              .info("Test Execution Started ✅");
    }

    @AfterSuite
    public void tearDownReport() {
        // flush report after suite
        if (extent != null) {
            extent.createTest("NopCommerce Automation Suite Finished")
                  .pass("All test scenarios execution completed 🎯");
            extent.flush();
        }
    }
}

