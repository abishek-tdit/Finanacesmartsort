package Pageclass.ADashboard;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ASales extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // Sales LOCATORS
    private final By salesWrapper = By.xpath("//span[normalize-space()='Sales']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Egypt']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Assiut Governorate']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Asyut']");

    private final By cityDropdown = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By flowDropdown = By.xpath("//span[@aria-label='Select Flow']");
    private final By selectFlowFromDropdown = By.xpath("//span[normalize-space()='By Zone Group']");

    private final By zoneGroupDropdown = By.xpath("//span[@aria-label='Select Zone Group']");
    private final By selectZoneGroupFromDropdown = By.xpath("//span[normalize-space()='Asyut D1 ZG1']");

    private final By zoneDropdown = By.xpath("//span[@aria-label='Select Zone']");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Asyut Zone 2']");

    private final By clickYear = By.xpath("//input[@placeholder='Select Year']");
    private final By selectYear = By.xpath("//span[normalize-space()='2026']");

    private final By allMonthsDropdown = By.xpath("//span[@aria-label='All Months']");
    private final By selectAllMonthsFromDropdown = By.xpath("//span[normalize-space()='All Months']");

    private final By allRequestorsDropdown = By.xpath("//span[@aria-label='All Requestors']");
    private final By selectAllRequestorsFromDropdown = By.xpath("//span[normalize-space()='Domestic Requestor']");

    private final By allCollectorsDropdown = By.xpath("//span[@aria-label='All Collectors']");
    private final By selectAllCollectorsFromDropdown = By.xpath("//span[normalize-space()='All Collectors']");

    private final By allCollectionCentersDropdown = By.xpath("//span[@aria-label='All Collection Centers']");
    private final By selectAllCollectionCentersFromDropdown = By.xpath("//span[normalize-space()='All Collection Centers']");

    private final By allMaterialsDropdown = By.xpath("//span[@aria-label='All Materials']");
    private final By selectAllMaterialsFromDropdown = By.xpath("//span[normalize-space()='All Materials']");

    // CONSTRUCTOR
    public ASales(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE SALES
    public void createSales() throws InterruptedException {

        Thread.sleep(3000);
        util.click(salesWrapper);

        util.click(countryDropdown);
        Thread.sleep(3000);
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        Thread.sleep(3000);
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        Thread.sleep(3000);
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        Thread.sleep(3000);
        util.click(selectCityFromDropdown);

        util.click(flowDropdown);
        Thread.sleep(3000);
        util.click(selectFlowFromDropdown);

        util.click(zoneGroupDropdown);
        Thread.sleep(3000);
        util.click(selectZoneGroupFromDropdown);

        util.click(zoneDropdown);
        Thread.sleep(3000);
        util.click(selectZoneFromDropdown);

        util.click(clickYear);
        Thread.sleep(3000);
        util.click(selectYear);

        util.click(allMonthsDropdown);
        Thread.sleep(3000);
        util.click(selectAllMonthsFromDropdown);

        util.click(allRequestorsDropdown);
        Thread.sleep(3000);
        util.click(selectAllRequestorsFromDropdown);

        util.click(allCollectorsDropdown);
        Thread.sleep(3000);
        util.click(selectAllCollectorsFromDropdown);

        util.click(allCollectionCentersDropdown);
        Thread.sleep(3000);
        util.click(selectAllCollectionCentersFromDropdown);

        util.click(allMaterialsDropdown);
        Thread.sleep(3000);
        util.click(selectAllMaterialsFromDropdown);
    }
}
