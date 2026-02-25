package Pageclass.DOrdersSummary;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RoOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================
    private final By ordersSummary = By.xpath("//span[normalize-space()='Orders Summary']");

    private final By roOrdersWrapper = By.xpath("//span[normalize-space()='RO Orders']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allRequestorTypesDropdown = By.xpath("//span[@aria-label='All Requestor Types']");
    private final By selectAllRequestorTypesFromDropdown = By.xpath("//*[text()='Domestic Requestor']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='India']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='TamilNadu']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Chennai']");

    private final By cityDropdown = By.xpath("//*[text()='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By flowDropdown = By.xpath("//*[text()='Select Flow']");
    private final By selectFlowFromDropdown = By.xpath("//*[text()='By District']");

    private final By districtDropdown = By.xpath("//*[text()='Select District']");
    private final By selectDistrictFromDropdown = By.xpath("//*[text()='Ambattur']");

    private final By zoneDropdown = By.xpath("//*[text()='Select Zone']");
    private final By selectZoneFromDropdown = By.xpath("//*[text()='Ambattur zone 2']");

    private final By clickRequestorIDFilter = By.xpath("//th[.//span[normalize-space()='Requestor ID']]//button[contains(@class,'p-column-filter-menu-button')]");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By startsWithDropdown = By.xpath("//*[text()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//*[text()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//*[text()='Apply']");

    private final By viewRequestDetails = By.xpath("//body[1]/div[1]/div[1]/div[1]/p-table[1]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/button[1]/span[1]");

    // CONSTRUCTOR
    public RoOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE RO ORDERS
    public void createRoOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(ordersSummary);
        Thread.sleep(3000);
        util.click(roOrdersWrapper);
        Thread.sleep(3000);

        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.click(clickApply);

        util.click(allRequestorTypesDropdown);
        util.delay();
        util.click(selectAllRequestorTypesFromDropdown);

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

        util.click(clickRequestorIDFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.delay();
        util.sendKeys(enterFilter, "54228");

        util.click(apply);
        util.delay();

        util.delay();
        util.click(viewRequestDetails);


    }
}