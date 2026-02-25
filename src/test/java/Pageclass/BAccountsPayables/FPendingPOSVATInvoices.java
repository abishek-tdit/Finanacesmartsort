package Pageclass.BAccountsPayables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FPendingPOSVATInvoices extends Baseclass {

    private final WebDriver driver;
    private final Utility util;


    // ================== CONSTRUCTOR ==================
    public FPendingPOSVATInvoices(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);

    }

    // ================== LOCATORS ==================
    private final By pendingPOSVATInvoicesWrapper = By.xpath("//span[normalize-space()='Pending POS VAT Invoices']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Chennai']");

    private final By cityDropdown = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By districtDropdown = By.xpath("//span[@aria-label='Select District']");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ambattur']");

    private final By zoneDropdown = By.xpath("//span[@aria-label='Select Zone']");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ambattur zone 1']");

    // ==================  METHODS ==================

    public void createPendingPOSVATInvoices() throws InterruptedException {
        Thread.sleep(3000);
        util.click(pendingPOSVATInvoicesWrapper);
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

        util.click(districtDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);
    }
}


