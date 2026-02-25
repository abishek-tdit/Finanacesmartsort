package Pageclass.KMasterInformation;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EConfigurationSettings extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // CONSTRUCTOR
    public EConfigurationSettings(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

// ================== LOCATORS ==================

    private final By configurationSettingsWrapper = By.xpath("//span[normalize-space()='Configuration Settings']");

    private final By clickActionEdit = By.xpath("//span[@class='p-button-icon pi pi-pencil']");

    private final By functionalityNameDropdown = By.xpath("//span[@aria-label='COLLECTORINVOICE']");
    private final By selectFunctionalityNameFromDropdown = By.xpath("//span[@class='ng-star-inserted']");

    private final By durationDropdown = By.xpath("//span[@aria-label='Daily']");
    private final By selectDurationFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Monthly']");

    private final By fixedTimeDropdown = By.xpath("//input[@id='templatedisplay']");
    private final By selectFixedTimeFromDropdown = By.xpath("//button[@aria-label='Next Hour']");
    private final By closeFixedTimeDropdown = By.xpath("//i[@class='pi pi-clock cursor-pointer ng-star-inserted']");

    private final By fixedDateDropdown = By.xpath("//p-calendar[@formcontrolname='fixedDate']//input");
    private final By selectFixedDate = By.xpath("//span[normalize-space()='5']");

    private final By cancelButton = By.xpath("//span[normalize-space()='Cancel']");

    // ================== METHOD ==================

    public void createConfigurationSettings() throws InterruptedException {

        Thread.sleep(3000);
        util.click(configurationSettingsWrapper);

        util.delay();
        util.click(clickActionEdit);

        util.click(functionalityNameDropdown);
        util.delay();
        util.click(selectFunctionalityNameFromDropdown);

        util.click(durationDropdown);
        util.delay();
        util.click(selectDurationFromDropdown);

        util.click(fixedTimeDropdown);
        util.delay();
        util.click(selectFixedTimeFromDropdown);
        util.delay();
        util.click(closeFixedTimeDropdown);

        util.click(fixedDateDropdown);
        util.delay();
        util.click(selectFixedDate);

        util.delay();
        util.click(cancelButton);
    }
}
