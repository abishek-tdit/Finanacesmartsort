package Pageclass.JSalesSummary;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ACustomDate  extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================
    private final By saleSummary = By.xpath("//span[normalize-space()='Sales Summary']");

    private final By customDateWrapper = By.xpath("//span[normalize-space()='Custom Date']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth1 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By orderTypeDropdown = By.xpath("//span[@aria-label='Request Order (RO)']");
    private final By selectOrderTypeFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Delivery Order (DO)']");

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
    public ACustomDate(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Custom Date
    public void createCustomDate() throws InterruptedException {

        Thread.sleep(3000);
        util.click(saleSummary);

        Thread.sleep(3000);
        util.click(customDateWrapper);
        Thread.sleep(3000);

        util.click(startDateDropdown);
        util.delay();
        util.click(previousMonth1);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.click(clickApply);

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


