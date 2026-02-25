package Testcase;

import Base.Baseclass;
import Pageclass.HRewardHistory.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class HRewardHistoryTest extends Baseclass {
    @Test(priority = 29, description = "Verify creating a new Partner Redeem Summary Ledger works correctly")
    public void createPartnerRedeemSummaryLedgerTest() throws InterruptedException {
        APartnerRedeemSummaryLedger createPartnerRedeemSummaryLedger = new APartnerRedeemSummaryLedger((WebDriver) driver);
        createPartnerRedeemSummaryLedger.createPartnerRedeemSummaryLedger();
    }
    @Test(priority = 30, description = "Verify creating a new Cash Redeem Summary Ledger works correctly")
    public void createCashRedeemSummaryLedgerTest() throws InterruptedException {
        BCashRedeemSummaryLedger createCashRedeemSummaryLedger = new BCashRedeemSummaryLedger((WebDriver) driver);
        createCashRedeemSummaryLedger.createCashRedeemSummaryLedger();
    }
    @Test(priority = 31, description = "Verify creating a new POS Redeem Summary Ledger works correctly")
    public void createPOSRedeemSummaryLedgerTest() throws InterruptedException {
        CPOSRedeemSummaryLedger createPOSRedeemSummaryLedger = new CPOSRedeemSummaryLedger((WebDriver) driver);
        createPOSRedeemSummaryLedger.createPOSRedeemSummaryLedger();
    }
    @Test(priority = 32, description = "Verify creating a new Pending Partner Requests works correctly")
    public void createPendingPartnerRequestsTest() throws InterruptedException {
        DPendingPartnerRequests createPendingPartnerRequests = new DPendingPartnerRequests((WebDriver) driver);
        createPendingPartnerRequests.createPendingPartnerRequests();
    }
    @Test(priority = 33, description = "Verify creating a new Pending Cash Requests works correctly")
    public void createPendingCashRequestsTest() throws InterruptedException {
        EPendingCashRequests createPendingCashRequests = new EPendingCashRequests((WebDriver) driver);
        createPendingCashRequests.createPendingCashRequests();
    }
    @Test(priority = 34, description = "Verify creating a new Inventory works correctly")
    public void createInventoryTest() throws InterruptedException {
        FInventory createInventory = new FInventory((WebDriver) driver);
        createInventory.createInventory();
    }
}
