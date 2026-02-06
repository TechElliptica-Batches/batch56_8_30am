package seleniumlearning;
import org.testng.annotations.Test;

public class Automation2 extends TestCaseBase{
    @Test
    public void verify_dashboard_for_successful_login(){
        loginPage.login("standard_user", "secret_sauce");
        // assertion
    }
}
