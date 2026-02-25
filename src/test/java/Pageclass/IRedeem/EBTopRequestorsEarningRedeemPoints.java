package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EBTopRequestorsEarningRedeemPoints extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS For Top Requestors Earning ==================

    private final By topRequestorsEarningWrapper = By.xpath("//span[normalize-space()='Top Requestors Earning']");

//    private final By startDateDropdown = By.xpath("//input[@placeholder='Select Start Date']");
//    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");
//
//    private final By endDateDropdown = By.xpath("//input[@placeholder='Select End Date']");
//    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
//
//    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By top250Dropdown = By.xpath("//span[@aria-label='Top 250']");
    private final By selectTop250FromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Top 200']");

    private final By allRequestorTypesDropdown = By.xpath("//span[@aria-label='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//span[normalize-space()='Corporate Requestor']");

//    private final By clickReset = By.xpath("//div[@id='pn_id_552']//span[@class='p-button-label'][normalize-space()='Reset']");
//
//    private final By countryDropdown = By.xpath("//div[@id='pn_id_585']//span[@aria-label='Select Country'][normalize-space()='Select Country']");
//    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");
//
//    private final By regionDropdown = By.xpath("//div[@id='pn_id_587']//span[@aria-label='Select Region'][normalize-space()='Select Region']");
//    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    // CONSTRUCTOR
    public EBTopRequestorsEarningRedeemPoints(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Top Requestors Earning
    public void createTopRequestorsEarning() throws InterruptedException {

        Thread.sleep(2000);
        util.click(topRequestorsEarningWrapper);

//        util.delay();
//        util.click(startDateDropdown);
//        util.delay();
//        util.click(selectStartDateFromDropdown);
//
//        util.click(endDateDropdown);
//        util.delay();
//        util.click(selectEndDateFromDropdown);
//
//        util.click(clickApply);

        util.click(top250Dropdown);
        util.delay();
        util.click(selectTop250FromDropdown);

        util.click(allRequestorTypesDropdown);
        util.delay();
        util.click(selectAllRequestorTypesFromDropdown);

//        util.delay();
//        util.click(clickReset);
//
//        util.click(countryDropdown);
//        util.delay();
//        util.click(selectCountryFromDropdown);
//
//        util.click(regionDropdown);
//        util.delay();
//        util.click(selectRegionFromDropdown);
    }
}
