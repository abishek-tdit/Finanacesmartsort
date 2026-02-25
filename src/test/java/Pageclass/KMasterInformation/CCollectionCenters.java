package Pageclass.KMasterInformation;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CCollectionCenters extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

// ================== LOCATORS ==================

    private final By collectionCentersWrapper = By.xpath("//span[normalize-space()='Collection Centers']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Chennai']");

    private final By cityDropdown = By.xpath("//span[normalize-space()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By clickCollectionCenterIdFilter = By.xpath("//th[.//text()[normalize-space()='Collection Center ID']]//p-columnfilter//button");

    private final By matchAllDropdown = By.xpath("//span[normalize-space()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//span[normalize-space()='Match Any']");

    private final By startsWithDropdown = By.xpath("//span[normalize-space()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//span[normalize-space()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//span[normalize-space()='Apply']");

    // CONSTRUCTOR
    public CCollectionCenters(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }
    //  METHOD TO CREATE CollectionCenters
    public void createCollectionCenters() throws InterruptedException {

        Thread.sleep(3000);
        util.click(collectionCentersWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(clickCollectionCenterIdFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.sendKeys(enterFilter, "54222");

        util.delay();
        util.click(apply);
        util.delay();
    }
}
