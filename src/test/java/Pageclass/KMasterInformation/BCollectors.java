package Pageclass.KMasterInformation;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BCollectors extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

// ================== LOCATORS ==================

    private final By collectorsWrapper = By.xpath("//span[normalize-space()='Collectors']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By cityDropdown = By.xpath("//span[normalize-space()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickCollectorIdFilter = By.xpath("//th[.//text()[normalize-space()='Collector ID']]//p-columnfilter//button");

    private final By matchAllDropdown = By.xpath("//span[normalize-space()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//span[normalize-space()='Match Any']");

    private final By startsWithDropdown = By.xpath("//span[normalize-space()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//span[normalize-space()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//span[normalize-space()='Apply']");

    private final By clickActionEdit = By.xpath("//tbody/tr[1]/td[1]/button[1]");
    private final By enterIBANNo = By.xpath("//input[@name='ibanNo']");
    private final By enterBeneficiaryName = By.xpath("//input[@name='beneficiaryName']");
    private final By enterBICCode = By.xpath("//input[@name='bicCode']");

    private final By clickCancel = By.xpath("//span[normalize-space()='Cancel']");

    // CONSTRUCTOR
    public BCollectors(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }
    //  METHOD TO CREATE Collectors
    public void createCollectors() throws InterruptedException {

        Thread.sleep(3000);
        util.click(collectorsWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        Thread.sleep(2000);
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(clickCollectorIdFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.sendKeys(enterFilter, "811");

        util.delay();
        util.click(apply);
        util.delay();

        util.delay();
        util.click(clickActionEdit);

        // 🔹 Clear + SendKeys (IMPORTANT)
        util.delay();
        util.sendKeys(enterIBANNo, "SA3634748494040987654321");
        util.sendKeys(enterBeneficiaryName, "Test");
        util.sendKeys(enterBICCode, "363987654");

        util.delay();
        util.click(clickCancel);
    }
}
