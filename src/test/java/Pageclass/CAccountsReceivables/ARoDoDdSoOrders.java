package Pageclass.CAccountsReceivables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARoDoDdSoOrders extends Baseclass{
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By roDoDdSoOrdersWrapper = By.xpath("//span[normalize-space()='RO/DO/DD/SO Orders']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");
    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allOrderTypesDropdown = By.xpath("//span[@aria-label='All Order Types']");
    private final By selectAllOrderTypesFromDropdown = By.xpath("//span[normalize-space()='Request Order']");

    private final By countryDropdown = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    // CONSTRUCTOR
    public ARoDoDdSoOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Ro/Do/Dd/So/Orders
    public void createRoDoDdSoOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(roDoDdSoOrdersWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(allOrderTypesDropdown);
        util.delay();
        util.click(selectAllOrderTypesFromDropdown);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);
    }
}
