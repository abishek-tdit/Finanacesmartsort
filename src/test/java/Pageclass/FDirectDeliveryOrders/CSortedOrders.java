package Pageclass.FDirectDeliveryOrders;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CSortedOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By sortedOrdersWrapper = By.xpath("//span[normalize-space()='Sorted Orders']");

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

    private final By clickSortedOrderDateFilter = By.xpath("//th[.//span[normalize-space()='Sorted Order Date']]//button");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By startsWithDropdown = By.xpath("//span[@aria-label='Date is']");
    private final By selectStartsWithFromDropdown = By.xpath("//span[normalize-space()='Date is not']");

    private final By clickFilter = By.xpath("//input[@placeholder='Filter']");
    private final By clickPreviousMonth1 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectDate = By.xpath("//span[normalize-space()='5']");
    private final By apply = By.xpath("//button[@aria-label='Apply']");

    private final By viewSortedOrderLineDetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");

    private final By goBack = By.xpath("//span[@class='pi pi-arrow-left p-button-icon ng-star-inserted']");


    // CONSTRUCTOR
    public CSortedOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE SortedOrders
    public void createSortedOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(sortedOrdersWrapper);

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

        util.click(clickSortedOrderDateFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.click(clickFilter);
        util.click(clickPreviousMonth1);
        util.delay();
        util.click(selectDate);
        util.delay();
        util.click(apply);
        util.delay();

        util.delay();
        util.click(viewSortedOrderLineDetails);
        util.delay();
        util.click(goBack);
    }
}