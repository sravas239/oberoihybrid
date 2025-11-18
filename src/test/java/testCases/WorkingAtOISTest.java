package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.WorkingAtOISPage;

public class WorkingAtOISTest extends BaseClass {

    WorkingAtOISPage workingAtOISPage;

    @BeforeMethod
    public void initializeBrowser() {
        workingAtOISPage = new WorkingAtOISPage(driver);
    }

    @Test(priority = 1)
    public void verifyCurrentOpeningsNavigation() {
        workingAtOISPage.clickCurrentOpenings();
        Assert.assertTrue(workingAtOISPage.getPageTitle().contains("Current Openings"), 
                "Navigation to Current Openings failed!");
    }

    @Test(priority = 2)
    public void verifyWorkingInMumbaiNavigation() {
        workingAtOISPage.clickWorkingInMumbai();
        Assert.assertTrue(workingAtOISPage.getPageTitle().contains("Working"), 
                "Navigation to Working in Mumbai/India failed!");
    }

    @AfterMethod
    public void closeBrowser() {
        tearDown();
    }
}

