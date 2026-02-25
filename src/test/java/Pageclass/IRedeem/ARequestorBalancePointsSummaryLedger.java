package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARequestorBalancePointsSummaryLedger extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================
    private final By clickRedeem = By.xpath("//span[normalize-space()='Redeem']");

    private final By requestorBalancePointsSummaryLedgerWrapper = By.xpath("//span[normalize-space()='Requestor Balance Points Summary Ledger']");

    private final By allRequestorTypesDropdown = By.xpath("//*[text()='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    // CONSTRUCTOR
    public ARequestorBalancePointsSummaryLedger(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE RequestorBalancePointsSummaryLedger
    public void createRequestorBalancePointsSummaryLedger() throws InterruptedException {

        Thread.sleep(3000);
        util.click(clickRedeem);
        Thread.sleep(3000);
        util.click(requestorBalancePointsSummaryLedgerWrapper);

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


