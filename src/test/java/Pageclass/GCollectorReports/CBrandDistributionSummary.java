package Pageclass.GCollectorReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CBrandDistributionSummary extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By brandDistributionSummaryWrapper = By.xpath("//span[normalize-space()='Brand Distribution Summary']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By currencyDropdown = By.xpath("//span[@aria-label='Saudi Arabia']");
    private final By selectCurrencyFromDropdown = By.xpath("//*[text()='India']");

    private final By clickBrandCodeFilter = By.xpath("//th[.//span[normalize-space()='Brand Code']]//button[contains(@class,'p-column-filter-menu-button')]");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By startsWithDropdown = By.xpath("//*[text()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//*[text()='Contains']");

    private final By enterBrandCode = By.xpath("//input[@placeholder='Brand Code']");
    private final By apply = By.xpath("//*[text()='Apply']");


    // CONSTRUCTOR
    public CBrandDistributionSummary(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Brand Distribution Summary
    public void createBrandDistributionSummary() throws InterruptedException {

        Thread.sleep(3000);
        util.click(brandDistributionSummaryWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(currencyDropdown);
        util.delay();
        util.click(selectCurrencyFromDropdown);

        util.delay();
        util.click(clickBrandCodeFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.delay();
        util.sendKeys(enterBrandCode, "PNDDGCYGG");

        util.delay();
        util.click(apply);
        util.delay();
    }
}