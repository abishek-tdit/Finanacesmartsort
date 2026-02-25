package Pageclass.ADashboard;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BAccountsPayables extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // AccountsPayables LOCATORS
    private final By accountsPayablesWrapper = By.xpath("//span[normalize-space()='Accounts Payables']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Bqaiq Project']");

    private final By cityDropdown = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown = By.xpath("//*[text()='Bqaiq']");

    private final By clickYear = By.xpath("//input[@placeholder='Select Year']");
    private final By selectYear = By.xpath("//*[text()=' 2026 ']");

    private final By allMonthsDropdown = By.xpath("//span[@aria-label='All Months']");
    private final By selectAllMonthsFromDropdown = By.xpath("//span[normalize-space()='All Months']");

    private final By allRequestorsDropdown = By.xpath("//span[@aria-label='All Requestors']");
    private final By selectAllRequestorsFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By allCollectorsDropdown = By.xpath("//span[@aria-label='All Collectors']");
    private final By selectAllCollectorsFromDropdown = By.xpath("//*[text()='All Collectors']");

    // CONSTRUCTOR
    public BAccountsPayables(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE AccountsPayables
    public void createAccountsPayables() throws InterruptedException {

        Thread.sleep(3000);
        util.click(accountsPayablesWrapper);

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

        util.click(clickYear);
        util.delay();
        util.click(selectYear);

        util.click(allMonthsDropdown);
        util.delay();
        util.click(selectAllMonthsFromDropdown);

        util.click(allRequestorsDropdown);
        util.delay();
        util.click(selectAllRequestorsFromDropdown);

        util.click(allCollectorsDropdown);
        util.delay();
        util.click(selectAllCollectorsFromDropdown);
    }
}
