package Testcase;

import Base.Baseclass;
import Pageclass.DOrdersSummary.RoOrders;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import static java.sql.DriverManager.getDriver;

public class DOrdersSummaryTest extends Baseclass {

    @Test(priority = 20, description = "Verify creating a new Ro Orders works correctly")
    public void  createRoOrdersTest() throws InterruptedException {
        RoOrders createRoOrders = new RoOrders((WebDriver) driver);
        createRoOrders.createRoOrders();
    }
}