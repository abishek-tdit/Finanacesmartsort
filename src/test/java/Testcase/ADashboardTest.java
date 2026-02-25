package Testcase;

import Base.Baseclass;
import Pageclass.ADashboard.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class ADashboardTest extends Baseclass {

    @Test(priority = 2, description = "Verify creating a new sales works correctly")
    public void createSalesTest() throws InterruptedException {
        ASales createSales = new ASales((WebDriver) driver);
        createSales.createSales();
    }
    @Test(priority = 3, description = "Verify creating a new Accounts Payables works correctly")
    public void createAccountsPayablesTest() throws InterruptedException {
        BAccountsPayables createAccountsPayables = new BAccountsPayables((WebDriver) driver);
        createAccountsPayables.createAccountsPayables();
    }
    @Test(priority = 4, description = "Verify creating a new Accounts Receivables works correctly")
    public void createAccountsReceivablesTest() throws InterruptedException {
        CAccountsReceivables createAccountsReceivables = new CAccountsReceivables((WebDriver) driver);
        createAccountsReceivables.createAccountsReceivables();
    }
    @Test(priority = 5, description = "Verify creating a new Finance Health Executive Summary works correctly")
    public void createFinanceHealthExecutiveSummaryTest() throws InterruptedException {
        DFinanceHealthExecutiveSummary createFinanceHealthExecutiveSummary = new DFinanceHealthExecutiveSummary((WebDriver) driver);
        createFinanceHealthExecutiveSummary.createFinanceHealthExecutiveSummary();
    }
    @Test(priority = 6, description = "Verify creating a new Payables Liabilities Approvals works correctly")
    public void createPayablesLiabilitiesApprovalsTest() throws InterruptedException {
        EPayablesLiabilitiesApprovals createPayablesLiabilitiesApprovals = new EPayablesLiabilitiesApprovals((WebDriver) driver);
        createPayablesLiabilitiesApprovals.createPayablesLiabilitiesApprovals();
    }
    @Test(priority = 7, description = "Verify creating a new Revenue Operations Analysis works correctly")
    public void createRevenueOperationsAnalysisTest() throws InterruptedException {
        FRevenueOperationsAnalysis createRevenueOperationsAnalysis = new FRevenueOperationsAnalysis((WebDriver) driver);
        createRevenueOperationsAnalysis.createRevenueOperationsAnalysis();
    }
}