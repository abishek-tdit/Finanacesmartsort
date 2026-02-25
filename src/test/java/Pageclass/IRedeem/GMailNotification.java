package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GMailNotification extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================
    private final By mailNotificationWrapper = By.xpath("//span[normalize-space()='Mail Notification']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    // CONSTRUCTOR
    public GMailNotification(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE CashRedeem
    public void createMailNotification() throws InterruptedException {

        Thread.sleep(3000);
        util.click(mailNotificationWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.delay();
        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickApply);
        Thread.sleep(5000);
    }
}

