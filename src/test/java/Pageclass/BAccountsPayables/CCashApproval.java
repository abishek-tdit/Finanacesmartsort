package Pageclass.BAccountsPayables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CCashApproval extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // CONSTRUCTOR
    public CCashApproval(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    // ================== LOCATORS ==================

    private final By cashApprovalWrapper = By.xpath("//a[.//span[normalize-space()='Cash Approval']]");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//li[@role='option']//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select a Region']");
    private final By selectRegionFromDropdown = By.xpath("//li[@role='option']//span[normalize-space()='TamilNadu']");

    private final By clickViewButton = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By clickRedeemReferenceNo = By.xpath("//body[1]/div[3]/div[1]/div[1]/div[1]/p-table[1]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]");
    private final By clickApprove = By.xpath("//span[normalize-space()='Approve']");
    private final By confirmation = By.xpath("//span[normalize-space()='No']");

    //corporate
    private final By corporate = By.xpath("//span[normalize-space()='Corporate']");

    private final By countryDropdown1 = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown1 = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown1 = By.xpath("//span[@aria-label='Select a Region']");
    private final By selectRegionFromDropdown1 = By.xpath("//span[normalize-space()='TamilNadu']");


    //  METHOD TO CREATE Cash Approval
    public void createCashApproval() throws InterruptedException {
       Thread.sleep(4000);
        util.click(cashApprovalWrapper);
        Thread.sleep(3000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.delay();
        util.click(clickViewButton);
        util.delay();
        util.click(clickRedeemReferenceNo);
        util.delay();
        util.click(clickApprove);
        util.delay();
        util.click(confirmation);

        //corporate
        util.click(corporate);

        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionFromDropdown1);
    }
}