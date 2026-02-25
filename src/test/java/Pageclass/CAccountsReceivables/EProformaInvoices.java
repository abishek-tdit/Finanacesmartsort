package Pageclass.CAccountsReceivables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EProformaInvoices extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By ProformaInvoicesWrapper = By.xpath("//span[normalize-space()='Proforma Invoices']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//span[normalize-space()='21']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By allStatusDropdown = By.xpath("//span[@aria-label='All Status']");
    private final By selectAllStatusFromDropdown = By.xpath("//span[normalize-space()='Pending']");

    private final By allPaymentStatusDropdown = By.xpath("//span[@aria-label='All Payment Status']");
    private final By selectAllPaymentStatusFromDropdown = By.xpath("//span[normalize-space()='UnPaid']");

    private final By countryDropdown = By.xpath("//span[normalize-space()='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[normalize-space()='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Al-Jawf Region']");

    private final By projectDropdown = By.xpath("//span[normalize-space()='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Sakaka Project']");

    private final By clickCollectionCenterFilter = By.xpath("//th[.//span[normalize-space()='Collection Center']]//button[contains(@class,'p-column-filter-menu-button')]");

    private final By matchAllDropdown = By.xpath("//span[normalize-space()='Match All']");
    private final By selectMatchAllFromDropdown = By.xpath("//span[normalize-space()='Match Any']");

    private final By startsWithDropdown = By.xpath("//span[normalize-space()='Starts with']");
    private final By selectStartsWithFromDropdown = By.xpath("//span[normalize-space()='Contains']");

    private final By enterFilter = By.xpath("//input[@placeholder='Filter']");
    private final By apply = By.xpath("//span[normalize-space()='Apply']");

    private final By viewProformaInvoice = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By clickCancel = By.xpath("//div[contains(@class,'p-dialog-header')]//button[contains(@class,'p-dialog-header-close')]");

    // CONSTRUCTOR
    public EProformaInvoices(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE ProformaInvoices
    public void createProformaInvoices() throws InterruptedException {

        Thread.sleep(3000);
        util.click(ProformaInvoicesWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(clickApply);

        util.click(allStatusDropdown);
        util.delay();
        util.click(selectAllStatusFromDropdown);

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

        util.delay();
        util.click(clickCollectionCenterFilter);

        util.click(matchAllDropdown);
        util.delay();
        util.click(selectMatchAllFromDropdown);

        util.click(startsWithDropdown);
        util.delay();
        util.click(selectStartsWithFromDropdown);

        util.sendKeys(enterFilter, "Bqaiq contractor");

        util.delay();
        util.click(apply);
        util.delay();

        util.click(viewProformaInvoice);
        util.delay();
        util.click(clickCancel);
    }
}
