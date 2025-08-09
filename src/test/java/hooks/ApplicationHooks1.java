package hooks;

import java.io.File;
import java.io.IOException;
import java.sql.DriverManager;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory1;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentReportManager;



public class ApplicationHooks1 {
	
	private DriverFactory1 driverFactory;
	private WebDriver driver;

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("🔁 Starting Scenario: " + scenario.getName());
        ExtentReportManager.startTest(scenario.getName());

        // Initialize the driver
        driverFactory = new DriverFactory1();
		driver = driverFactory.initDriver();

        // Navigate to base URL
        //WebDriver driver = DriverFactory.getDriver();
        //driver.get(ConfigManager.get("baseUrl"));
    }
    @After(order = 2)
    public void takeScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            // 1. Take screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 2. Save to disk
            String screenshotDir = System.getProperty("user.dir") + "/src/main/resources/screenshots/";
            new File(screenshotDir).mkdirs(); // ensure directory exists

            String fileName = scenario.getName().replaceAll(" ", "_") + ".png";
            File destFile = new File(screenshotDir + fileName);

            try {
                Files.copy(srcFile.toPath(), destFile.toPath());
            } catch (IOException e) {
                e.printStackTrace();
            }

            // 3. Attach to report (memory)
            try {
                byte[] screenshotBytes = Files.readAllBytes(destFile.toPath());
                scenario.attach(screenshotBytes, "image/png", fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }

            System.out.println("📸 Screenshot saved: " + destFile.getAbsolutePath());
        }
    }

    @After(order = 0)
    public void quitBrowser() {
    	driver.quit();
    }
    @After(order = 1)
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            ExtentReportManager.getTest().fail("Scenario Failed: " + scenario.getName());
        } else {
            ExtentReportManager.getTest().pass("Scenario Passed: " + scenario.getName());
        }
    }

    @AfterAll
    public static void afterAll() {
        ExtentReportManager.flushReports();
    }
}
