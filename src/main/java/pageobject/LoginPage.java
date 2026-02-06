package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        this.driver  = driver;
    }

    public static By username = By.xpath("//*[@id=\"user-name\"]");
    public static By password = By.xpath("//*[@id=\"password\"]");

    public static By loginBtn = By.xpath("//*[@id=\"login-button\"]");
    public static By errorMsg = By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3");


    public void login(String username, String password){
        driver.findElement(LoginPage.username).sendKeys(username);
        driver.findElement(LoginPage.password).sendKeys(password);
        driver.findElement(LoginPage.loginBtn).click();

    }
    public String getErrorMsg(){
        String errorMsg = driver.findElement(LoginPage.errorMsg).getText();
        return errorMsg;
    }
}
