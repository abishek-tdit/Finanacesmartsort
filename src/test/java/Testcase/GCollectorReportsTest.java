package Testcase;

import Base.Baseclass;
import Pageclass.GCollectorReports.ACollectorPaymentSummaryLedger;
import Pageclass.GCollectorReports.BCollectorInvoiceSummary;
import Pageclass.GCollectorReports.CBrandDistributionSummary;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import static java.sql.DriverManager.getDriver;

public class GCollectorReportsTest extends Baseclass {

    @Test(priority = 26, description = "Verify creating a new Collector Payment Summary Ledger works correctly")
    public void createCollectorPaymentSummaryLedgerTest() throws InterruptedException {
        ACollectorPaymentSummaryLedger createCollectorPaymentSummaryLedger = new ACollectorPaymentSummaryLedger((WebDriver) driver);
        createCollectorPaymentSummaryLedger.createCollectorPaymentSummaryLedger();
    }
    @Test(priority = 27, description = "Verify creating a new Collector Invoice Summary works correctly")
    public void createCollectorInvoiceSummaryTest() throws InterruptedException {
        BCollectorInvoiceSummary createCollectorInvoiceSummary = new BCollectorInvoiceSummary((WebDriver) driver);
        createCollectorInvoiceSummary.createCollectorInvoiceSummary();
    }
    @Test(priority = 28, description = "Verify creating a new Brand Distribution Summary works correctly")
    public void createBrandDistributionSummaryTest() throws InterruptedException {
        CBrandDistributionSummary createBrandDistributionSummary = new CBrandDistributionSummary((WebDriver) driver);
        createBrandDistributionSummary.createBrandDistributionSummary();
    }
}