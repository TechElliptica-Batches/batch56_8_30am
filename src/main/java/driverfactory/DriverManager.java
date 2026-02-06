package driverfactory;

import org.openqa.selenium.WebDriver;

public class DriverManager {



    public static void openUrl(WebDriver driver, String url){
        driver.get(url);
    }
    public static void maximizeWindow(WebDriver driver){
        driver.manage().window().maximize();
    }

}
