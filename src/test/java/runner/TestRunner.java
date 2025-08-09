package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/feature/sample.feature",
    		glue = {"stepdefinition", "hooks"},
    plugin = {"pretty", "html:target/cucumber-reports.html",
    		"json:target/cucumber-reports/CucumberTestReport.json",
    		"rerun:target/failedrerun.txt",},
    
    monochrome = true,
    tags = "@Smoke"
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No extra code needed here
	static {
        System.out.println("Runner loaded.");
        System.out.println("Runner loaded.");
        
    }
	public TestRunner() {
        System.out.println("TestRunner constructor invoked.");
    }
}
