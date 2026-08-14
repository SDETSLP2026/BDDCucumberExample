package stepDefs;

import driver.driverManager.CreateDriver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.Dashboard;
import pages.Login;

import java.util.List;
import java.util.Map;

public class LoginStepDefs {

    private Login login;
    private Dashboard dashboard;
    private WebDriver driver;

    public LoginStepDefs(){
//        WebDriverManager.chromedriver().setup(); => shifted to Hooks
//        driver = new ChromeDriver(); => shifted to Hooks
        driver = CreateDriver.getInstance().getDriver();
        driver.manage().window().maximize();
    }

    @Given("The user has launched url {string}")
    public void launchURL(String url) {
//        driver.get(url);
        System.out.println("The URL is launched.");
    }

    @Given("The user has entered the credentials")
    public void enterCredentials(DataTable table) {
        List<Map<String,String>> credentials = table.asMaps(String.class, String.class);
        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(credentials.get(0).get("UserName"));
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(credentials.get(0).get("Password"));
        System.out.println("The credentials are entered.");
    }

//    @Given("The user has entered the credentials")
//    public void enterCredentials(DataTable table) {
//        Map<String,String> map = table.asMap(String.class, String.class);
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(map.get("UserName"));
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(map.get("Password"));
//        System.out.println("The credentials are entered.");
//    }

    @Given("user has entered username {string} and password {string}")
    public void enterCredentials1(String UserName, String Password) {
        login = new Login(driver);
        login.UserName.sendKeys(UserName);
        login.Password.sendKeys(Password);

//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(UserName);
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(Password);
    }

    @When("The user has clicked on the login button")
    public void clickOnLogin() {
        login.LoginBtn.click();
//        driver.findElement(By.xpath("//input[@id='login-button']")).click();
        System.out.println("The Login button is clicked. ");

    }

    @Then("The user should be land on the {string} Dashboard page")
    public void verifyProductsOnDashboard(String text) {
        dashboard = new Dashboard(driver);
        Assert.assertTrue(dashboard.ProductsLabel.isDisplayed());
        System.out.println("The element Products is verified.");

    }

    @Then("The user should verify {string} Dashboard page")
    public void verifyTextOnDashboard(String arg0) {
        Assert.assertTrue(dashboard.BackPack.isDisplayed());
        System.out.println("The element Sauce Labs Backpack is verified.");
    }
}
