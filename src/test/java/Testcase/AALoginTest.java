package Testcase;
import Base.Baseclass;
import Pageclass.LoginPage;
import org.testng.annotations.Test;


public class AALoginTest extends Baseclass {

    private static final String USERNAME = "SuperFinance";
    private static final String PASSWORD = "SuperFinance@123";

    @Test(priority = 1)
    public void loginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("SuperFinance", "SuperFinance@123");
    }

}
