package locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class sample_Locators {

    @FindBy(id = "username")
    public WebElement usernameInput;

    @FindBy(id = "password")
    public WebElement passwordInput;

    @FindBy(xpath = "//button[normalize-space()='SIGN IN']")
    public WebElement loginButton;
}
