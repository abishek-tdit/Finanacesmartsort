package Testcase;

import Base.Baseclass;

import Pageclass.BAccountsPayables.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class BAccountsPayablesTest extends Baseclass {

    @Test(priority = 8, description = "Verify creating a new Collector Pending Invoices works correctly")
    public void createCollectorPendingInvoicesTest() throws InterruptedException {
        ACollectorPendingInvoices createCollectorPendingInvoices = new ACollectorPendingInvoices((WebDriver) driver);
        createCollectorPendingInvoices.createCollectorPendingInvoices();
    }
    @Test(priority = 9, description = "Verify creating a new Partner Approval works correctly")
    public void createPartnerApprovalTest() throws InterruptedException {
        BPartnerApproval createPartnerApproval = new BPartnerApproval((WebDriver) driver);
        createPartnerApproval.createPartnerApproval();
    }
    @Test(priority = 10, description = "Verify creating a new create Cash Approval works correctly")
    public void createCashApprovalTest() throws InterruptedException {
        CCashApproval createCashApproval = new CCashApproval((WebDriver) driver);
        createCashApproval.createCashApproval();
    }
    @Test(priority = 11, description = "Verify creating a new create Partner TopUp Invoice works correctly")
    public void createPartnerTopUpPurchaseRequestTest() throws InterruptedException {
        DPartnerTopUpPurchaseRequest createPartnerTopUpPurchaseRequest = new DPartnerTopUpPurchaseRequest((WebDriver) driver);
        createPartnerTopUpPurchaseRequest.createPartnerTopUpPurchaseRequest();
    }
    @Test(priority = 12, description = "Verify creating a new create Requestor Payment Summary works correctly")
    public void createRequestorPaymentSummaryTest() throws InterruptedException {
        ERequestorPaymentSummary createRequestorPaymentSummary = new ERequestorPaymentSummary((WebDriver) driver);
        createRequestorPaymentSummary.createRequestorPaymentSummary();
    }
    @Test(priority = 13, description = "Verify creating a new create Pending POS VAT Invoices works correctly")
    public void createPendingPOSVATInvoicesTest() throws InterruptedException {
        FPendingPOSVATInvoices createPendingPOSVATInvoices = new FPendingPOSVATInvoices((WebDriver) driver);
        createPendingPOSVATInvoices.createPendingPOSVATInvoices();
    }
}

