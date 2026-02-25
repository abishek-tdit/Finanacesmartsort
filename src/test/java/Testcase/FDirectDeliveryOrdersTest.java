package Testcase;

import Base.Baseclass;
import Pageclass.FDirectDeliveryOrders.ADeliveryOrdersByCash;
import Pageclass.FDirectDeliveryOrders.BDeliveryOrdersByDigital;
import Pageclass.FDirectDeliveryOrders.CSortedOrders;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import static java.sql.DriverManager.getDriver;

public class FDirectDeliveryOrdersTest extends Baseclass {

    @Test(priority = 23, description = "Verify creating a new Delivery Orders By Cash works correctly")
    public void createDeliveryOrdersByCashTest() throws InterruptedException {
        ADeliveryOrdersByCash createDeliveryOrdersByCash = new ADeliveryOrdersByCash((WebDriver) driver);
        createDeliveryOrdersByCash.createDeliveryOrdersByCash();
    }
    @Test(priority = 24, description = "Verify creating a new Delivery Orders By Digital works correctly")
    public void createDeliveryOrdersByDigitalTest() throws InterruptedException {
        BDeliveryOrdersByDigital createDeliveryOrdersByDigital = new BDeliveryOrdersByDigital((WebDriver) driver);
        createDeliveryOrdersByDigital.createDeliveryOrdersByDigital();
    }
    @Test(priority = 25, description = "Verify creating a new SortedOrders works correctly")
    public void createSortedOrdersTest() throws InterruptedException {
        CSortedOrders createSortedOrders = new CSortedOrders((WebDriver) driver);
        createSortedOrders.createSortedOrders();
    }
}