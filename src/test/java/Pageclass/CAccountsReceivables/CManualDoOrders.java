package Pageclass.CAccountsReceivables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CManualDoOrders extends Baseclass{
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By manualDoOrdersWrapper = By.xpath("//span[normalize-space()='Manual DO Orders']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select a Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select a Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By collectionCenterDropdown = By.xpath("//span[@aria-label='Select a Collectioncenter']");
    private final By selectCollectionCenterDropdown = By.xpath("//span[normalize-space()='sampleee']");


    // CONSTRUCTOR
    public CManualDoOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE ManualDoOrders
    public void createManualDoOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(manualDoOrdersWrapper);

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
        util.click(selectCollectionCenterDropdown);
    }
}
