package Pageclass.JSalesSummary;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CWeekly extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

// ================== LOCATORS ==================

    private final By weeklyWrapper = By.xpath("//span[normalize-space()='Weekly']");

    private final By orderTypeDropdown = By.xpath("//span[normalize-space()='Request Order (RO)']");
    private final By selectOrderTypeFromDropdown = By.xpath("//span[normalize-space()='Delivery Order (DO)']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By cityDropdown = By.xpath("//span[normalize-space()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By flowDropdown = By.xpath("//span[normalize-space()='Select Flow']");
    private final By selectFlowFromDropdown = By.xpath("//span[normalize-space()='By District']");

    private final By districtDropdown = By.xpath("//span[normalize-space()='Select District']");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown = By.xpath("//span[normalize-space()='Select Zone']");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ishbilliyah Zone2']");


    // CONSTRUCTOR
    public CWeekly(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Weekly
    public void createWeekly() throws InterruptedException {

        Thread.sleep(3000);
        util.click(weeklyWrapper);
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



