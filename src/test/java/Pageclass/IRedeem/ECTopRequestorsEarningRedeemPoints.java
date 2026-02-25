package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ECTopRequestorsEarningRedeemPoints extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS For Top Requestors by Quantity ==================

    private final By topRequestorsByQuantityWrapper = By.xpath("//span[normalize-space()='Top Requestors by Quantity']");

//    private final By startDateDropdown = By.xpath("//input[@class='ng-tns-c2791360511-89 p-inputtext p-component ng-star-inserted']");
//    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");
//
//    private final By endDateDropdown = By.xpath("//input[@class='ng-tns-c2791360511-90 p-inputtext p-component ng-star-inserted']");
//    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
//
//    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By top250Dropdown = By.xpath("//span[@aria-label='Top 250']");
    private final By selectTop250FromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Top 200']");

    private final By allRequestorTypesDropdown = By.xpath("//span[@aria-label='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Corporate Requestor']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    // CONSTRUCTOR
    public ECTopRequestorsEarningRedeemPoints(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Top Requestors by Quantity
    public void createTopRequestorsByQuantity() throws InterruptedException {

        Thread.sleep(2000);
        util.click(topRequestorsByQuantityWrapper);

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

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
    }
}
