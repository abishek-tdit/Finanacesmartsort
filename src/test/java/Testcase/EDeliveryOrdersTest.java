package Testcase;

import Base.Baseclass;
import Pageclass.EDeliveryOrders.ADeliveryOrders;
import Pageclass.EDeliveryOrders.BSoBasedDeliveryOrders;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import static java.sql.DriverManager.getDriver;

public class EDeliveryOrdersTest extends Baseclass {
    @Test(priority = 21, description = "Verify creating a new Delivery Orders works correctly")
    public void createDeliveryOrdersTest() throws InterruptedException {
        ADeliveryOrders createDeliveryOrders = new ADeliveryOrders((WebDriver) driver);
        createDeliveryOrders.createDeliveryOrders();
    }
    @Test(priority = 22, description = "Verify creating a new So Based Delivery Orders works correctly")
    public void createSoBasedDeliveryOrdersTest() throws InterruptedException {
        BSoBasedDeliveryOrders createSoBasedDeliveryOrders = new BSoBasedDeliveryOrders((WebDriver) driver);
        createSoBasedDeliveryOrders.createSoBasedDeliveryOrders();
    }
}
