package Pageclass.BAccountsPayables;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DPartnerTopUpPurchaseRequest extends Baseclass {

    private final WebDriver driver;
    private final Utility util;

    // CONSTRUCTOR
    public DPartnerTopUpPurchaseRequest(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    // ================== LOCATORS ==================

    private final By partnerTopUpPurchaseRequestWrapper = By.xpath("//span[normalize-space()='Partner Topup Purchase Request']");

    private final By clickActionEdit = By.xpath("//span[contains(@class,'pi-pencil')]");

    private final By enterThresholdAmount = By.xpath("//input[@id='minAmount']");
    private final By enterTopUpAmount = By.xpath("//input[@id='maxAmount']");
    private final By enterMinThresholdAmount = By.xpath("//input[@id='minThreshold']");
    private final By enterMaxThresholdAmount = By.xpath("//input[@id='maxThreshold']");

    private final By enterBankName = By.xpath("//input[@name='bankName']");
    private final By enterBeneficiaryName = By.xpath("//input[@name='beneficiary']");
    private final By enterIBANNo = By.xpath("//input[@name='ibanNo']");
    private final By enterBICCode = By.xpath("//input[@name='bicCode']");

    private final By cancelButton = By.xpath("//span[normalize-space()='Cancel']");

    // ================== METHOD ==================

    public void createPartnerTopUpPurchaseRequest() throws InterruptedException {

        Thread.sleep(3000);
        util.click(partnerTopUpPurchaseRequestWrapper);

        util.delay();
        util.click(clickActionEdit);

        // 🔹 Clear + SendKeys (IMPORTANT)
        util.delay();
        util.sendKeys(enterThresholdAmount, "6000");

        util.sendKeys(enterTopUpAmount, "85000");

        util.sendKeys(enterMinThresholdAmount, "3000");

        util.sendKeys(enterMaxThresholdAmount, "8000");

        util.sendKeys(enterBankName, "Nothing");

        util.sendKeys(enterBeneficiaryName, "Nothing");

        util.sendKeys(enterIBANNo, "SA0381111111618111167518");

        util.delay();
        util.sendKeys(enterBICCode, "CBA54321");


        util.delay();
        util.click(cancelButton);
    }
}
