package Testcase;

import Base.Baseclass;
import Pageclass.IRedeem.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;



public class IRedeemTest extends Baseclass {
    @Test(priority = 35, description = "Verify creating a new Requestor Balance Points Summary Ledger works correctly")
    public void createRequestorBalancePointsSummaryLedgerTest() throws InterruptedException {
        ARequestorBalancePointsSummaryLedger createRequestorBalancePointsSummaryLedger = new ARequestorBalancePointsSummaryLedger((WebDriver) driver);
        createRequestorBalancePointsSummaryLedger.createRequestorBalancePointsSummaryLedger();
    }
    @Test(priority = 36, description = "Verify creating a new Requestor Utilized Points Summary Ledger works correctly")
    public void createRequestorUtilizedPointsSummaryLedgerTest() throws InterruptedException {
        BRequestorUtilizedPointsSummaryLedger createRequestorUtilizedPointsSummaryLedger = new BRequestorUtilizedPointsSummaryLedger((WebDriver) driver);
        createRequestorUtilizedPointsSummaryLedger.createRequestorUtilizedPointsSummaryLedger();
    }
    @Test(priority = 37, description = "Verify creating a new Payout Velocity works correctly")
    public void createPayoutVelocityTest()  {
        CPayoutVelocity createPayoutVelocity = new CPayoutVelocity((WebDriver) driver);
        createPayoutVelocity.createPayoutVelocity();
    }
    @Test(priority = 38, description = "Verify creating a new Requestor Points Liability works correctly")
    public void createRequestorPointsLiabilityTest() throws InterruptedException {
        DRequestorPointsLiability createRequestorPointsLiability = new DRequestorPointsLiability((WebDriver) driver);
        createRequestorPointsLiability.createRequestorPointsLiability();
    }
    // 🔹 Test for Top Requestors Redeem
    @Test(priority = 39, description = "Verify creating Top Requestors Redeem works correctly")
    public void createTopRequestorsRedeemTest() throws InterruptedException {

        EATopRequestorsEarningRedeemPoints createTopRequestorsRedeem = new EATopRequestorsEarningRedeemPoints((WebDriver) driver);
        createTopRequestorsRedeem.createTopRequestorsRedeem();
    }
    // 🔹 Test for Top Requestors Earning
    @Test(priority = 40, description = "Verify creating Top Requestors Earning works correctly")
    public void createTopRequestorsEarningTest() throws InterruptedException {
        EBTopRequestorsEarningRedeemPoints page = new EBTopRequestorsEarningRedeemPoints(driver);
        page.createTopRequestorsEarning();
    }
    // 🔹 Test for Top Requestors By Quantity
    @Test(priority = 41, description = "Verify creating Top Requestors By Quantity works correctly")
    public void createTopRequestorsByQuantityTest() throws InterruptedException {

        ECTopRequestorsEarningRedeemPoints createTopRequestorsByQuantity = new ECTopRequestorsEarningRedeemPoints((WebDriver) driver);
        createTopRequestorsByQuantity.createTopRequestorsByQuantity();
    }
    // 🔹 Test for Cash Redeem
    @Test(priority = 42, description = "Verify creating Cash Redeem in Historical Fund Movement Report works correctly")
    public void createCashRedeemTest() {

        FHistoricalFundMovementReport report = new FHistoricalFundMovementReport((WebDriver) driver);
        report.createCashRedeem();
    }
    // 🔹 Test for TopUp
    @Test(priority = 43, description = "Verify creating TopUp in Historical Fund Movement Report works correctly")
    public void createTopUpTest()  {

        FHistoricalFundMovementReport report = new FHistoricalFundMovementReport((WebDriver) driver);
        report.createTopUp();
    }
    // 🔹 Test for Collector
    @Test(priority = 44, description = "Verify creating Collector in Historical Fund Movement Report works correctly")
    public void createCollectorTest()  {

        FHistoricalFundMovementReport report = new FHistoricalFundMovementReport((WebDriver) driver);
        report.createCollector();
    }
    // 🔹 Test for POS
    @Test(priority = 45, description = "Verify creating POS in Historical Fund Movement Report works correctly")
    public void createPOSTest()  {

        FHistoricalFundMovementReport report = new FHistoricalFundMovementReport((WebDriver) driver);
        report.createPOS();
    }
    @Test(priority = 46, description = "Verify creating a new Mail Notification works correctly")
    public void createMailNotificationTest() throws InterruptedException {
        GMailNotification createMailNotification = new GMailNotification((WebDriver) driver);
        createMailNotification.createMailNotification();
    }
}
