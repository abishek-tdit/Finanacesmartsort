package Pageclass.GCollectorReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ACollectorPaymentSummaryLedger extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================
    private final By collectorReports = By.xpath("//span[normalize-space()='Collector Reports']");

    private final By collectorPaymentSummaryLedgerWrapper = By.xpath("//span[normalize-space()='Collector Payment Summary']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
//    private final By clickNextMonth = By.xpath("//button[@aria-label='Next Month']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allCollectorTypesDropdown = By.xpath("//span[@aria-label='All Collector Types']");
    private final By selectAllCollectorTypesFromDropdown = By.xpath("//*[text()='Individual']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Bqaiq Project']");

    private final By cityDropdown = By.xpath("//*[text()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//*[text()='Bqaiq']");

    private final By viewPaymentDetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By viewOrderLineDetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");

    private final By goBack2 = By.xpath("//p-button[@icon='pi pi-arrow-left']//button");
    private final By goBack1 = By.xpath("//p-button[@icon='pi pi-arrow-left']//button");

    // CONSTRUCTOR
    public ACollectorPaymentSummaryLedger(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE CollectorPaymentSummaryLedger
    public void createCollectorPaymentSummaryLedger() throws InterruptedException {

        Thread.sleep(3000);
        util.click(collectorReports);
        Thread.sleep(3000);
        util.click(collectorPaymentSummaryLedgerWrapper);
        Thread.sleep(3000);

        util.click(startDateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
//        util.click(clickNextMonth);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(allCollectorTypesDropdown);
        util.delay();
        util.click(selectAllCollectorTypesFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.delay();
        util.click(viewPaymentDetails);
        Thread.sleep(3000);
        util.click(viewOrderLineDetails);

        util.delay();
        util.click(goBack2);
        util.delay();
        util.click(goBack1);
    }
}