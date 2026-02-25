package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CPayoutVelocity extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By payoutVelocityWrapper = By.xpath("//span[normalize-space()='Payout Velocity']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    // CONSTRUCTOR
    public CPayoutVelocity(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Payout Velocity
    public void createPayoutVelocity() {

        util.waitForLoaderToDisappear();
        util.delay();
        util.waitAndClick(payoutVelocityWrapper);

        util.waitForLoaderToDisappear();
        util.delay();
        util.waitAndClick(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.waitAndClick(selectStartDateFromDropdown);

        util.waitAndClick(endDateDropdown);
        util.delay();
        util.waitAndClick(selectEndDateFromDropdown);

        util.waitAndClick(clickApply);

        util.waitForLoaderToDisappear();

        util.waitAndClick(countryDropdown);
        util.delay();
        util.waitAndClick(selectCountryFromDropdown);

        util.waitAndClick(regionDropdown);
        util.delay();
        util.waitAndClick(selectRegionFromDropdown);
    }


}


