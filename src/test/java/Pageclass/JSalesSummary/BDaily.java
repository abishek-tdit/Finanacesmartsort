package Pageclass.JSalesSummary;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BDaily extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

// ================== LOCATORS ==================

    private final By dailyWrapper = By.xpath("//span[normalize-space()='Daily']");

    private final By orderTypeDropdown = By.xpath("//span[@aria-label='Request Order (RO)']");
    private final By selectOrderTypeFromDropdown = By.xpath("//span[normalize-space()='Delivery Order (DO)']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='India']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='TamilNadu']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Chennai']");

    private final By cityDropdown = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By flowDropdown = By.xpath("//span[@aria-label='Select Flow']");
    private final By selectFlowFromDropdown = By.xpath("//span[normalize-space()='By District']");

    private final By districtDropdown = By.xpath("//span[@aria-label='Select District']");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ambattur']");

    private final By zoneDropdown = By.xpath("//span[@aria-label='Select Zone']");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ambattur zone 1']");


    // CONSTRUCTOR
    public BDaily(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Daily
    public void createDaily() throws InterruptedException {

        Thread.sleep(3000);
        util.click(dailyWrapper);
        Thread.sleep(3000);

        util.click(orderTypeDropdown);
        util.delay();
        util.click(selectOrderTypeFromDropdown);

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

        util.click(flowDropdown);
        util.delay();
        util.click(selectFlowFromDropdown);

        util.click(districtDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);
    }
}



