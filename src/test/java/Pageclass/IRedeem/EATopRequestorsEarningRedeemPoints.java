package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EATopRequestorsEarningRedeemPoints extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS For Top Requestors Redeem ==================

    private final By topRequestorsEarningRedeemPointsWrapper = By.xpath("//span[normalize-space()='Top Requestors Earning & Redeem Points']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Select Start Date']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='Select End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By top250Dropdown = By.xpath("//*[text()='Top 250']");
    private final By selectTop250FromDropdown = By.xpath("//*[text()='Top 200']");

    private final By allRequestorTypesDropdown = By.xpath("//*[text()='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");


    // CONSTRUCTOR
    public EATopRequestorsEarningRedeemPoints(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Top Requestors Redeem
    public void createTopRequestorsRedeem() throws InterruptedException {

        Thread.sleep(3000);
        util.click(topRequestorsEarningRedeemPointsWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(top250Dropdown);
        util.delay();
        util.click(selectTop250FromDropdown);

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