package Pageclass.ADashboard;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CAccountsReceivables extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // AccountsReceivables LOCATORS
    private final By accountsReceivablesWrapper = By.xpath("//span[normalize-space()='Accounts Receivables']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Bqaiq Project']");

    private final By monthlyDropdown = By.xpath("//span[@aria-label='Monthly']");
    private final By selectMonthlyFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Yearly']");

    private final By clickYear = By.xpath("//input[@placeholder='Select Year']");
    private final By selectYear = By.xpath("//*[text()=' 2026 ']");

    private final By allMonthsDropdown = By.xpath("//span[@aria-label='All Months']");
    private final By selectAllMonthsFromDropdown = By.xpath("//span[normalize-space()='All Months']");

    private final By allCollectionCentersDropdown = By.xpath("//span[@aria-label='All Collection Centers']");
    private final By selectAllCollectionCentersFromDropdown = By.xpath("//div[@title='All Collection Centers']");

    // CONSTRUCTOR
    public CAccountsReceivables(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Accounts Receivables
    public void createAccountsReceivables() throws InterruptedException {

        Thread.sleep(3000);
        util.click(accountsReceivablesWrapper);


        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(monthlyDropdown);
        util.delay();
        util.click(selectMonthlyFromDropdown);

        util.click(clickYear);
        util.delay();
        util.click(selectYear);

        util.click(allMonthsDropdown);
        util.delay();
        util.click(selectAllMonthsFromDropdown);

        util.click(allCollectionCentersDropdown);
        util.delay();
        util.click(selectAllCollectionCentersFromDropdown);
    }
}


