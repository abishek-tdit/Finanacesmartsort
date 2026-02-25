package Pageclass.FDirectDeliveryOrders;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BDeliveryOrdersByDigital extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By deliveryOrdersByDigitalWrapper = By.xpath("//span[normalize-space()='Delivery Orders By Digital']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='India']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='TamilNadu']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Chennai']");

    private final By clickReset = By.xpath("//span[normalize-space()='Reset']");

    // CONSTRUCTOR
    public BDeliveryOrdersByDigital(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Delivery Orders By Digital
    public void createDeliveryOrdersByDigital() throws InterruptedException {

        Thread.sleep(3000);
        util.click(deliveryOrdersByDigitalWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);


        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickApply);


        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);


        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);


        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.delay();
        util.click(clickReset);
    }
}