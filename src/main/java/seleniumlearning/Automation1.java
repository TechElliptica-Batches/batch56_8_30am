package seleniumlearning;

import org.testng.Assert;
import org.testng.annotations.Test;


public class Automation1 extends TestCaseBase{
    @Test
    public void verify_error_msg_for_empty_credentials(){
        loginPage.login("", "");
        String actualErrorMsg = loginPage.getErrorMsg();
        String expectedErrorMsg = "Epic sadface: Username is required";
        Assert.assertEquals(actualErrorMsg, expectedErrorMsg, "Error message not match");
    }

    @Test
    public void verify_error_msg_for_empty_username(){
        loginPage.login("", "secret_sauce");
        String errorMsg = loginPage.getErrorMsg();
        System.out.println(errorMsg);
    }

    @Test
    public void verify_error_msg_for_empty_password(){
        loginPage.login("standard_user", "");
        String errorMsg = loginPage.getErrorMsg();
        System.out.println(errorMsg);
    }

    @Test
    public void verify_error_msg_for_invalid_credentials(){
        loginPage.login("abcd", "xyz");
        String errorMsg = loginPage.getErrorMsg();
        System.out.println(errorMsg);
    }
}
