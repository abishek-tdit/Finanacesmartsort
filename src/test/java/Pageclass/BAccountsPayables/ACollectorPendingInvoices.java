package Pageclass.BAccountsPayables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ACollectorPendingInvoices extends Baseclass {

    private final WebDriver driver;
    private final Utility util;


    // ================== CONSTRUCTOR ==================
    public ACollectorPendingInvoices(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);

    }

    // ================== LOCATORS ==================
    private final By collectorPendingInvoicesWrapper = By.xpath("//span[normalize-space()='Collector Pending Invoices']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allCollectorsDropdown = By.xpath("//span[@aria-label='All Collectors']");
    private final By selectAllCollectorsFromDropdown = By.xpath("//span[normalize-space()='Individual']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By cityDropdown = By.xpath("//*[text()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickInvoiceLineDetails = By.xpath("//span[contains(@class,'pi-eye')]");

    private final By startDateDropdown1 = By.xpath("//input[@id='startDate']");
    private final By previousMonth1 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown1 = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown1 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown1 = By.xpath("//span[normalize-space()='21']");
    private final By clickApply1 = By.xpath("//span[normalize-space()='Apply']");

    private final By clickReset = By.xpath("//span[normalize-space()='Reset']");

    private final By countryDropdown1 = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown1 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown1 = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown1 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown1 = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown1 = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By cityDropdown1 = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown1 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By goBack = By.xpath("//span[@class='pi pi-arrow-left p-button-icon ng-star-inserted']");

    // ==================  METHODS ==================

    public void createCollectorPendingInvoices() throws InterruptedException {
        Thread.sleep(3000);
        util.click(collectorPendingInvoicesWrapper);
        Thread.sleep(3000);

        util.delay();
        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.delay();
        util.click(clickApply);

        util.click(allCollectorsDropdown);
        util.delay();
        util.click(selectAllCollectorsFromDropdown);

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
        util.click(clickInvoiceLineDetails);

        util.delay();
        util.click(startDateDropdown1);
        util.click(previousMonth1);
        util.delay();
        util.click(selectStartDateFromDropdown1);

        util.click(endDateDropdown1);
        util.delay();
        util.click(selectEndDateFromDropdown1);

        util.delay();
        util.click(clickApply1);
        util.delay();
        util.click(clickReset);
        util.delay();

        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionFromDropdown1);

        util.click(projectDropdown1);
        util.delay();
        util.click(selectProjectFromDropdown1);

        util.click(cityDropdown1);
        util.delay();
        util.click(selectCityFromDropdown1);

        util.click(goBack);

    }
}
