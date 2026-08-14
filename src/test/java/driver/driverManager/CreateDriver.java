package driver.driverManager;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateDriver {

//    private WebDriver driver;

    private ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private static CreateDriver INSTANCE;

    private CreateDriver() {

    }

    public static CreateDriver getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new CreateDriver();
        }
        return INSTANCE;
    }

    public void setDriver(String browser) {

        driver.set(DriverManager.getBrowserManager(browser).getDriver());

//        switch (browser.toLowerCase()) {
//            case "chrome":
//                WebDriverManager.chromedriver().setup();
//                driver = new ChromeDriver();
//                break;
//            case "firefox":
//                WebDriverManager.firefoxdriver().setup();
//                driver = new FirefoxDriver();
//                break;
//            default:
//                throw new IllegalArgumentException("Invalid browser");
//        }

//        driver = DriverManager.getBrowserManager(browser).getDriver();
    }

    public WebDriver getDriver() {
        return driver.get();
        //        return driver;
    }
}
