package Testcase;
import Base.Baseclass;
import Pageclass.JSalesSummary.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class JSalesSummaryTest extends Baseclass  {

    @Test(priority = 47, description = "Verify creating a new Custom Date works correctly")
    public void createCustomDateTest() throws InterruptedException {
        ACustomDate createCustomDate = new ACustomDate((WebDriver) driver);
        createCustomDate.createCustomDate();
    }
    @Test(priority = 48, description = "Verify creating a new Daily works correctly")
    public void createDailyTest() throws InterruptedException {
        BDaily createDaily = new BDaily((WebDriver) driver);
        createDaily.createDaily();
    }
    @Test(priority = 49, description = "Verify creating a new Weekly works correctly")
    public void createWeeklyTest() throws InterruptedException {
        CWeekly createWeekly = new CWeekly((WebDriver) driver);
        createWeekly.createWeekly();
    }
    @Test(priority = 50, description = "Verify creating a new Monthly works correctly")
    public void createMonthlyTest() throws InterruptedException {
        DMonthly createMonthly = new DMonthly((WebDriver) driver);
        createMonthly.createMonthly();
    }
    @Test(priority = 51, description = "Verify creating a new Yearly works correctly")
    public void createYearlyTest() throws InterruptedException {
        EYearly createYearly = new EYearly((WebDriver) driver);
        createYearly.createYearly();
    }
}
