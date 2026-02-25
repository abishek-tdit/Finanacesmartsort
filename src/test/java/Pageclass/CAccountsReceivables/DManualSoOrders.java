package Pageclass.CAccountsReceivables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DManualSoOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By manualSoOrdersWrapper = By.xpath("//span[normalize-space()='Manual SO Orders']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select a Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select a Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Chennai']");

    private final By collectionCenterDropdown = By.xpath("//span[@aria-label='Select a Collectioncenter']");
    private final By selectCollectionCenterFromDropdown = By.xpath("//span[normalize-space()='Test Collection center']");


            // CONSTRUCTOR
    public DManualSoOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Manual So Orders
    public void createManualSoOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(manualSoOrdersWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(collectionCenterDropdown);
        util.delay();
        util.click(selectCollectionCenterFromDropdown);
    }
}
