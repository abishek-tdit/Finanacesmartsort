package Pageclass.FDirectDeliveryOrders;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ADeliveryOrdersByCash extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By directDeliveryOrders = By.xpath("//a[.//span[normalize-space()='Direct Delivery Orders']]");
    private final By deliveryOrdersByCashWrapper = By.xpath("//span[normalize-space()='Delivery Orders By Cash']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allPaymentStatusDropdown = By.xpath("//span[@aria-label='All Payment Status']");
    private final By selectAllPaymentStatusFromDropdown = By.xpath("//*[text()='UnPaid']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='India']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='TamilNadu']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Chennai']");

    private final By clickDDOrderDateFilter = By.xpath("//th[.//span[normalize-space()='DD Order Date']]//button[contains(@class,'p-column-filter-menu-button')]");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By dateIsDropdown = By.xpath("//span[@aria-label='Date is']");
    private final By selectDateIsDropdown = By.xpath("//*[text()='Date is']");

    private final By clickFilter = By.xpath("//input[@placeholder='Filter']");
    private final By clickPreviousMonth1 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectDate = By.xpath("//span[normalize-space()='5']");
    private final By apply = By.xpath("//button[@aria-label='Apply']");

    private final By viewRODetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By viewCollectionCenterDetails = By.xpath("//span[@class='p-button-icon pi pi-eye']");

    // CONSTRUCTOR
    public ADeliveryOrdersByCash(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Delivery Orders By Cash
    public void createDeliveryOrdersByCash() throws InterruptedException {

        Thread.sleep(3000);
        util.click(directDeliveryOrders);

        util.delay();
        util.click(deliveryOrdersByCashWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(allPaymentStatusDropdown);
        util.delay();
        util.click(selectAllPaymentStatusFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(clickDDOrderDateFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(dateIsDropdown);
        util.delay();
        util.click(selectDateIsDropdown);

        util.click(clickFilter);
        util.click(clickPreviousMonth1);
        util.delay();
        util.click(selectDate);
        util.delay();
        util.click(apply);
        util.delay();

        Thread.sleep(3000);
        util.click(viewRODetails);
        Thread.sleep(3000);
        util.click(viewCollectionCenterDetails);


    }
}