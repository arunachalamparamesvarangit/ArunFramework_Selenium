package factory;

import config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory1 {
	public WebDriver driver;

    private static final ThreadLocal<WebDriver> driver1 = new ThreadLocal<>();

    /**
     * Initialize the WebDriver based on browser name in config.properties
     */
    public static WebDriver initDriver() {
        String browser = ConfigManager.get("browser").toLowerCase();
        System.out.println("Initializing driver for browser: " + browser);
        boolean isHeadless = Boolean.parseBoolean(ConfigManager.get("headless"));
     
        


        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (isHeadless) chromeOptions.addArguments("--headless=new");
                chromeOptions.addArguments("--start-maximized");
                chromeOptions.addArguments("--disable-notifications");
                driver1.set(new ChromeDriver(chromeOptions));
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (isHeadless) firefoxOptions.addArguments("--headless");
                firefoxOptions.addArguments("--width=1920");
                firefoxOptions.addArguments("--height=1080");
                driver1.set(new FirefoxDriver(firefoxOptions));
                break;

            default:
                throw new RuntimeException("❌ Invalid browser name in config.properties: " + browser);
        }
        System.out.println("Driver initialized: " + driver1.get());
        getDriver().manage().deleteAllCookies();
		getDriver().manage().window().maximize();
		return getDriver();
		
    }

    /**
     * Get the WebDriver instance for current thread
     */
    public synchronized static  WebDriver getDriver() {
        return driver1.get();
    }

    /**
     * Quit the WebDriver and clean up
     */
    
}
