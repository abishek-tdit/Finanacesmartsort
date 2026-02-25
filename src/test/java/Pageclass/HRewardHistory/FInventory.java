package Pageclass.HRewardHistory;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FInventory extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By inventoryWrapper = By.xpath("//span[normalize-space()='Inventory']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Select Start Date']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='Select End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By currencyDropdown = By.xpath("//*[text()='Saudi Riyal']");
    private final By selectCurrencyFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Saudi Riyal']");


    // CONSTRUCTOR
    public FInventory(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Inventory
    public void createInventory() throws InterruptedException {
        Thread.sleep(3000);
        util.click(inventoryWrapper);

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


    }
}

