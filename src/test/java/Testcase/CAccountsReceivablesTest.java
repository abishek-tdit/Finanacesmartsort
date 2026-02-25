package Testcase;

import Base.Baseclass;
import Pageclass.CAccountsReceivables.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;


public class CAccountsReceivablesTest extends Baseclass {

    @Test(priority = 14, description = "Verify creating a new Ro Do Dd So Orders works correctly")
    public void createRoDoDdSoOrdersTest() throws InterruptedException {
        ARoDoDdSoOrders roDoDdSoOrders = new ARoDoDdSoOrders((WebDriver) driver);
        roDoDdSoOrders.createRoDoDdSoOrders();
    }
    @Test(priority = 15, description = "Verify creating a new Manual Ro Orders works correctly")
    public void createManualRoOrdersTest() throws InterruptedException {
        BManualRoOrders manualRoOrders = new BManualRoOrders((WebDriver) driver);
        manualRoOrders.createManualRoOrders();
    }
    @Test(priority = 16, description = "Verify creating a new Manual Do Orders works correctly")
    public void createManualDoOrdersTest() throws InterruptedException {
        CManualDoOrders manualDoOrders = new CManualDoOrders((WebDriver) driver);
        manualDoOrders.createManualDoOrders();
    }
    @Test(priority = 17, description = "Verify creating a new Manual So Orders works correctly")
    public void createManualSoOrdersTest() throws InterruptedException {
        DManualSoOrders manualSoOrders = new DManualSoOrders((WebDriver) driver);
        manualSoOrders.createManualSoOrders();
    }
    @Test(priority = 18, description = "Verify creating a new Proforma Invoices works correctly")
    public void createProformaInvoicesTest() throws InterruptedException {
        EProformaInvoices proformaInvoices = new EProformaInvoices((WebDriver) driver);
        proformaInvoices.createProformaInvoices();
    }
    @Test(priority = 19, description = "Verify creating a new VAT Invoices works correctly")
    public void createVATInvoicesTest() throws InterruptedException {
        FVATInvoices vatInvoices = new FVATInvoices((WebDriver) driver);
        vatInvoices.createVATInvoices();
    }
}
