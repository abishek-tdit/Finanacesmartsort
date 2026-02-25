package Pageclass.HRewardHistory;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BCashRedeemSummaryLedger extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By cashRedeemSummaryLedgerWrapper = By.xpath("//span[normalize-space()='Cash Redeem Summary Ledger']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Select Start Date']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='Select End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allRequestorTypesDropdown = By.xpath("//*[text()='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By allRewardStatusDropdown = By.xpath("//*[text()='All Reward Status']");
    private final By selectAllRewardStatusFromDropdown = By.xpath("//*[text()='All Reward Status']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='India']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='TamilNadu']");

    // CONSTRUCTOR
    public BCashRedeemSummaryLedger(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE CashRedeemSummaryLedger
    public void createCashRedeemSummaryLedger() throws InterruptedException {

        Thread.sleep(3000);
        util.click(cashRedeemSummaryLedgerWrapper);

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

        util.click(allRewardStatusDropdown);
        util.delay();
        util.click(selectAllRewardStatusFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
    }
}

