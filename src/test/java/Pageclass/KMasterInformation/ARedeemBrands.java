package Pageclass.KMasterInformation;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARedeemBrands extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

// ================== LOCATORS ==================

    private final By redeemBrandsWrapper = By.xpath("//span[normalize-space()='Redeem Brands']");

    private final By currencyDropdown = By.xpath("//span[@aria-label='Saudi Arabia']");
    private final By selectCurrencyFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By clickBrandNameFilter = By.xpath("//th[.//text()[normalize-space()='Brand Name']]//p-columnfilter//button");

    private final By matchAllDropdown = By.xpath("//span[normalize-space()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//span[normalize-space()='Match Any']");

    private final By startsWithDropdown = By.xpath("//span[normalize-space()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//span[normalize-space()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//span[normalize-space()='Apply']");

    // CONSTRUCTOR
    public ARedeemBrands(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }
    //  METHOD TO CREATE RedeemBrands
    public void createRedeemBrands() throws InterruptedException {

        Thread.sleep(3000);
        util.click(redeemBrandsWrapper);
        Thread.sleep(3000);

        util.click(currencyDropdown);
        util.delay();
        util.click(selectCurrencyFromDropdown);

        util.click(clickBrandNameFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.sendKeys(enterFilter, "3M");
        util.delay();
        util.click(apply);
        Thread.sleep(3000);
    }
}