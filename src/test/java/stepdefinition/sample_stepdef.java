package stepdefinition;
import org.openqa.selenium.WebDriver;



import config.ConfigManager;
import factory.DriverFactory1;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageaction.Sample_Action;
import utils.ExtentReportManager;

public class sample_stepdef {

    private WebDriver driver;
    

    private Sample_Action Sample_Action_obj = new Sample_Action(DriverFactory1.getDriver());
	

    public sample_stepdef() {
        this.driver = DriverFactory1.getDriver();
        this.Sample_Action_obj = new Sample_Action(driver);
    }

    @Given("user is on Website")
    public void user_is_on_website() {
    	String url = ConfigManager.get("baseUrl");
    	DriverFactory1.getDriver().get(url);
    	ExtentReportManager.getTest().info("User navigated to login page");
    }

    @Given("user get title")
    public void user_get_title() {
        
        System.out.println(driver.getTitle());
        ExtentReportManager.getTest().info("User get title");
    }

    @When("user click on login button")
    public void user_click_on_login_button() throws InterruptedException {
        
        Sample_Action_obj.clickLogin();
    }
}