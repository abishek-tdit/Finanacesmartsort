package Pageclass.BAccountsPayables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BPartnerApproval extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== CONSTRUCTOR ==================
    public BPartnerApproval(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    // ================== LOCATORS ==================

    private final By partnerApprovalWrapper = By.xpath("//span[normalize-space()='Partner Approval']");

    //Domestic

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select a Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    private final By clickViewButton = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By clickRedeemReferenceNo = By.xpath("//tr[@class='p-element p-selectable-row ng-star-inserted']//td[1]");
    private final By clickApprove = By.xpath("//span[normalize-space()='Approve']");
    private final By confirmation = By.xpath("//span[normalize-space()='No']");

    //corporate
    private final By corporate = By.xpath("//span[normalize-space()='Corporate']");

    private final By countryDropdown1 = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown1 = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown1 = By.xpath("//span[@aria-label='Select a Region']");
    private final By selectRegionFromDropdown1 = By.xpath("//span[normalize-space()='TamilNadu']");

    // ================== METHODS ==================
    public void createPartnerApproval() throws InterruptedException {

        Thread.sleep(3000);
        util.click(partnerApprovalWrapper);
        Thread.sleep(3000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.delay();
        util.click(clickViewButton);
        Thread.sleep(3000);
        util.click(clickRedeemReferenceNo);
        Thread.sleep(3000);
        util.click(clickApprove);
        Thread.sleep(3000);
        util.click(confirmation);

        //corporate
        util.delay();
        util.click(corporate);

        Thread.sleep(3000);
        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionFromDropdown1);
        util.delay();
    }
}
