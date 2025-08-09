package pageaction;
import logger.LoggerHelper;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import locators.sample_Locators;

public class Sample_Action {

    private WebDriver driver;
    private sample_Locators samplelocator_obj;
    private static final Logger logger = LoggerHelper.getLogger(Sample_Action.class);


    public Sample_Action(WebDriver driver) {
        this.driver = driver;
        samplelocator_obj = new sample_Locators();
        PageFactory.initElements(driver, samplelocator_obj);
    }

    
    public void clickLogin() throws InterruptedException {
    	logger.info("Entering username logger testing");
    	Thread.sleep(2000);
    	samplelocator_obj.loginButton.click();
    	Thread.sleep(5000);
    	
    }
}
