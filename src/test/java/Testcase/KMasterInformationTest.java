package Testcase;

import Base.Baseclass;
import Pageclass.KMasterInformation.ARedeemBrands;
import Pageclass.KMasterInformation.BCollectors;
import Pageclass.KMasterInformation.CCollectionCenters;
import Pageclass.KMasterInformation.DPOSVendors;
import Pageclass.KMasterInformation.EConfigurationSettings;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class KMasterInformationTest extends Baseclass {

    @Test(priority = 52, description = "Verify creating a new RedeemBrands works correctly")
    public void createRedeemBrandsTest() throws InterruptedException {
        ARedeemBrands createRedeemBrands = new ARedeemBrands((WebDriver) driver);
        createRedeemBrands.createRedeemBrands();
    }
    @Test(priority = 53, description = "Verify creating a new Collectors works correctly")
    public void createCollectorsTest() throws InterruptedException {
        BCollectors createCollectors = new BCollectors((WebDriver) driver);
        createCollectors.createCollectors();
    }
    @Test(priority = 54, description = "Verify creating a new Collection Centers works correctly")
    public void createCollectionCentersTest() throws InterruptedException {
        CCollectionCenters createCollectionCenters = new CCollectionCenters((WebDriver) driver);
        createCollectionCenters.createCollectionCenters();
    }
    @Test(priority = 55, description = "Verify creating a new  POS Vendors works correctly")
    public void createPOSVendorsTest() throws InterruptedException {
        DPOSVendors createPOSVendors = new DPOSVendors((WebDriver) driver);
        createPOSVendors.createPOSVendors();
    }
    @Test(priority = 56, description = "Verify creating a new  Configuration Settings works correctly")
    public void createConfigurationSettingsTest() throws InterruptedException {
        EConfigurationSettings createConfigurationSettings = new EConfigurationSettings((WebDriver) driver);
        createConfigurationSettings.createConfigurationSettings();
    }
}
