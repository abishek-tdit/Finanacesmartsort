package Pageclass.EDeliveryOrders;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BSoBasedDeliveryOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By soBasedDeliveryOrdersWrapper = By.xpath("//span[normalize-space()='SO Based Delivery Orders']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Bqaiq Project']");

    private final By clickDeliveryOrderDateFilter = By.xpath("//th[.//span[normalize-space()='Delivery Order No']]//button");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By startsDropdown = By.xpath("//span[@aria-label='Starts with']");
    private final By selectStartsDropdown = By.xpath("//span[normalize-space()='Contains']");

    private final By enterDeliveryOrderNo = By.xpath("//input[@placeholder='Filter']");

    private final By apply = By.xpath("//*[text()='Apply']");

    private final By viewRODetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By viewCollectionCenterDetails = By.xpath("//span[@class='p-button-icon pi pi-eye']");

    private final By goBack1 = By.xpath("//p-button[@class='p-element backBtn mt-2']//button[@type='button']");
    private final By goBack2 = By.xpath("//p-button[@class='p-element backBtn mt-2']//button[@type='button']");

    // CONSTRUCTOR
    public BSoBasedDeliveryOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE SoBasedDeliveryOrders
    public void createSoBasedDeliveryOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(soBasedDeliveryOrdersWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(clickDeliveryOrderDateFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsDropdown);
        util.delay();
        util.click(selectStartsDropdown);

        util.delay();
        util.sendKeys(enterDeliveryOrderNo, "AB-DO-9805");

        util.delay();
        util.click(apply);
        util.delay();

        util.delay();
        util.click(viewRODetails);

        util.delay();
        util.click(viewCollectionCenterDetails);

        util.delay();
        util.click(goBack1);
        util.delay();
        util.click(goBack2);

    }
}