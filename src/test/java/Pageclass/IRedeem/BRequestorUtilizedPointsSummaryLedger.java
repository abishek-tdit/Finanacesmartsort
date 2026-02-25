package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BRequestorUtilizedPointsSummaryLedger extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By requestorUtilizedPointsSummaryLedgerWrapper = By.xpath("//span[normalize-space()='Requestor Utilized Points Summary Ledger']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allRequestorTypesDropdown = By.xpath("//*[text()='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    // CONSTRUCTOR
    public BRequestorUtilizedPointsSummaryLedger(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE RequestorUtilizedPointsSummaryLedger
    public void createRequestorUtilizedPointsSummaryLedger() throws InterruptedException {

        Thread.sleep(3000);
        util.click(requestorUtilizedPointsSummaryLedgerWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.click(clickApply);

        util.click(allRequestorTypesDropdown);
        util.delay();
        util.click(selectAllRequestorTypesFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
    }
}


