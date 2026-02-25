package Pageclass.IRedeem;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FHistoricalFundMovementReport extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    //Cash Redeem
    private final By historicalFundMovementReportWrapper = By.xpath("//span[normalize-space()='Historical Fund Movement Report']");

    private final By startDateDropdown1 = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown1 = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown1 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown1 = By.xpath("//span[normalize-space()='21']");

    private final By clickApply1 = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown1 = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown1 = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown1 = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown1 = By.xpath("//*[text()='Eastern Region']");

    //TopUp
    private final By topUpWrapper = By.xpath("//span[normalize-space()='Topup']");

    private final By startDateDropdown2 = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth2 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown2 = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown2 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown2 = By.xpath("//span[normalize-space()='15']");

    private final By clickApply2 = By.xpath("//span[normalize-space()='Apply']");

    private final By currencyDropdown2 = By.xpath("//*[text()='Saudi Riyal']");
    private final By selectCurrencyFromDropdown2 = By.xpath("//*[text()='Saudi Riyal']");

    //Collector
    private final By collectorWrapper = By.xpath("//span[normalize-space()='Collector']");

    private final By startDateDropdown3 = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth3 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown3 = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown3 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown3 = By.xpath("//span[normalize-space()='15']");

    private final By clickApply3 = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown3 = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown3 = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown3 = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown3 = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown3 = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown3 = By.xpath("//*[text()='Bqaiq Project']");

    private final By cityDropdown3 = By.xpath("//*[text()='Select City']");
    private final By selectCityFromDropdown3 = By.xpath("//*[text()='Bqaiq']");

    //POS
    private final By POSWrapper = By.xpath("//span[normalize-space()='POS']");

    private final By startDateDropdown4 = By.xpath("//input[@id='startDate']");
    private final By clickPreviousMonth4 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown4 = By.xpath("//span[normalize-space()='1']");

    private final By endDateDropdown4 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown4 = By.xpath("//span[normalize-space()='11']");

    private final By clickApply4 = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown4 = By.xpath("//*[text()='Select Country']");
    private final By selectCountryFromDropdown4 = By.xpath("//*[text()='Saudi Arabia']");

    private final By regionDropdown4 = By.xpath("//*[text()='Select Region']");
    private final By selectRegionFromDropdown4 = By.xpath("//*[text()='Eastern Region']");

    private final By projectDropdown4 = By.xpath("//*[text()='Select Project']");
    private final By selectProjectFromDropdown4 = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By cityDropdown4 = By.xpath("//*[text()='Select City']");
    private final By selectCityFromDropdown4 = By.xpath("//span[normalize-space()='Bqaiq']");

    // CONSTRUCTOR
    public FHistoricalFundMovementReport(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE CashRedeem
    public void createCashRedeem() {

        util.delay();
        util.click(historicalFundMovementReportWrapper);

        util.click(startDateDropdown1);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown1);

        util.click(endDateDropdown1);
        util.delay();
        util.click(selectEndDateFromDropdown1);
        util.click(clickApply1);

        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionFromDropdown1);
    }

    //  METHOD TO CREATE TopUp
    public void createTopUp() {

        util.delay();
        util.click(topUpWrapper);


        util.click(startDateDropdown2);
        util.click(clickPreviousMonth2);
        util.delay();
        util.click(selectStartDateFromDropdown2);

        util.click(endDateDropdown2);
        util.delay();
        util.click(selectEndDateFromDropdown2);
        util.click(clickApply2);

        util.click(currencyDropdown2);
        util.delay();
        util.click(selectCurrencyFromDropdown2);
    }

    //  METHOD TO CREATE collector
    public void createCollector() {

        util.delay();
        util.click(collectorWrapper);

        util.click(startDateDropdown3);
        util.click(clickPreviousMonth3);
        util.delay();
        util.click(selectStartDateFromDropdown3);

        util.click(endDateDropdown3);
        util.delay();
        util.click(selectEndDateFromDropdown3);
        util.click(clickApply3);

        util.click(countryDropdown3);
        util.delay();
        util.click(selectCountryFromDropdown3);

        util.click(regionDropdown3);
        util.delay();
        util.click(selectRegionFromDropdown3);

        util.click(projectDropdown3);
        util.delay();
        util.click(selectProjectFromDropdown3);

        util.click(cityDropdown3);
        util.delay();
        util.click(selectCityFromDropdown3);
    }

        //  METHOD TO CREATE POS
        public void createPOS () {

            util.delay();
            util.click(POSWrapper);

            util.click(startDateDropdown4);
            util.click(clickPreviousMonth4);
            util.delay();
            util.click(selectStartDateFromDropdown4);

            util.click(endDateDropdown4);
            util.delay();
            util.click(selectEndDateFromDropdown4);
            util.click(clickApply4);

            util.click(countryDropdown4);
            util.delay();
            util.click(selectCountryFromDropdown4);

            util.click(regionDropdown4);
            util.delay();
            util.click(selectRegionFromDropdown4);

            util.click(projectDropdown4);
            util.delay();
            util.click(selectProjectFromDropdown4);

            util.click(cityDropdown4);
            util.delay();
            util.click(selectCityFromDropdown4);
        }
    }