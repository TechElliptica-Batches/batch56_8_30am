package seleniumlearning;

import driverfactory.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pageobject.LoginPage;

public class TestCaseBase {
    WebDriver driver = null;
    LoginPage loginPage = null;

    // it will always execute before every test annotation
    @BeforeMethod
    public void setUpTestCase(){
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        DriverManager.openUrl(driver, "https://www.saucedemo.com/");
        DriverManager.maximizeWindow(driver);
    }

    @AfterMethod
    public void tearDown(){
        driver.close();
    }
//
}
