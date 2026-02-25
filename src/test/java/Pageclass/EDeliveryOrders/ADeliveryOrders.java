package Pageclass.EDeliveryOrders;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ADeliveryOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By deliveryOrdersParent = By.xpath("//span[normalize-space()='Delivery Orders' and ancestor::li[.//i[contains(@class,'submenu-toggler')]]]");

    private final By deliveryOrdersChildWrapper = By.xpath("//a[contains(@href,'/uikit/DeliveryOrders')]//span[normalize-space()='Delivery Orders']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allPaymentStatusDropdown = By.xpath("//span[@aria-label='Select Payment Status']");
    private final By selectAllPaymentStatusFromDropdown = By.xpath("//*[text()='UnPaid']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//*[text()='Bqaiq Project']");

    private final By clickCollectionCenterFilter = By.xpath("//th[.//span[normalize-space()='Collection Center']]//button[contains(@class,'p-column-filter-menu-button')]");

    private final By matchAllDropdown = By.xpath("//*[text()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//*[text()='Match Any']");

    private final By startsWithDropdown = By.xpath("//*[text()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//*[text()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//*[text()='Apply']");

    private final By viewRODetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By viewCollectionCenterDetails = By.xpath("//span[@class='p-button-icon pi pi-eye']");

    private final By goBack1 = By.xpath("//p-button[@class='p-element backBtn mt-2']//button[@type='button']");
    private final By goBack2 = By.xpath("//p-button[@class='p-element backBtn mt-2']//button[@type='button']");

    // CONSTRUCTOR
    public ADeliveryOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Delivery Orders
    public void createDeliveryOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(deliveryOrdersParent);
        Thread.sleep(3000);
        util.click(deliveryOrdersChildWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(allPaymentStatusDropdown);
        util.delay();
        util.click(selectAllPaymentStatusFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(clickCollectionCenterFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.sendKeys(enterFilter, "sampleee");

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