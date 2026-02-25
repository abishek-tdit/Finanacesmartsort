package Pageclass.ADashboard;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EPayablesLiabilitiesApprovals extends Baseclass {

    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By payablesLiabilitiesApprovalsWrapper = By.xpath("//span[normalize-space()='Payables, Liabilities & Approvals']");

    private final By dateDropdown = By.xpath("//input[@id='icondisplay']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");
    private final By nextMonthDec = By.xpath("//button[@aria-label='Next Month']");
    private final By nextMonthJan = By.xpath("//button[@aria-label='Next Month']");
    private final By nextMonthFeb = By.xpath("//button[@aria-label='Next Month']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By countryDropdown = By.xpath("//span[@aria-label='All Countries']");
    private final By selectCountry = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='All Regions']");
    private final By selectRegion = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By allProjectDropdown = By.xpath("//span[@aria-label='All Projects']");
    private final By selectAllProject = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By allCitiesDropdown = By.xpath("//span[@aria-label='All Cities']");
    private final By selectAllCitiesFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By allCollectionCenterDropdown = By.xpath("//span[contains(text(),'All Collection Centers')]");
    private final By selectAllCollectionCenterFromDropdown = By.xpath("//span[normalize-space()='All Collection Centers']");


    // ================== CONSTRUCTOR ==================

    // CONSTRUCTOR
    public EPayablesLiabilitiesApprovals(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Payables Liabilities Approvals
    public void createPayablesLiabilitiesApprovals() throws InterruptedException {

        Thread.sleep(3000);
        util.click(payablesLiabilitiesApprovalsWrapper);
        Thread.sleep(3000);

        util.click(dateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);
        util.click(nextMonthDec);
        util.click(nextMonthJan);
        util.click(nextMonthFeb);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountry);

        util.click(regionDropdown);
        Thread.sleep(5000);
        util.click(selectRegion);

        util.click(allProjectDropdown);
        util.delay();
        util.click(selectAllProject);

        util.click(allCitiesDropdown);
        util.delay();
        util.click(selectAllCitiesFromDropdown);

        util.click(allCollectionCenterDropdown);
        util.delay();
        util.click(selectAllCollectionCenterFromDropdown);
        util.delay();
    }
}
