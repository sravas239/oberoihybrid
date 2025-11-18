package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.LearningPage;

public class LearningTest extends BaseClass {

    LearningPage learningPage;

    @BeforeMethod
    public void initializeBrowser() {
        learningPage = new LearningPage(driver);
    }

    @Test(priority = 1)
    public void verifyIBContinuumNavigation() {
        learningPage.clickIBContinuum();
       Assert.assertTrue(learningPage.getPageTitle().contains("Continuum"), "Navigation to IB Continuum failed");
       driver.close();
    }

    @Test(priority = 2)
    public void verifyIBPYPNavigation() {
        learningPage.clickIBPYP();
        Assert.assertTrue(learningPage.getPageTitle().contains("PYP"), "Navigation to IB PYP failed");
        driver.close();
    }

    @Test(priority = 3)
    public void verifySTEMNavigation() {
        learningPage.clickSTEM();
        Assert.assertTrue(learningPage.getPageTitle().contains("STEM"), "Navigation to STEM page failed");
        driver.close();
    }

    @Test(priority = 4)
    public void verifyDigitalLiteracyNavigation() {
        learningPage.clickDigitalLiteracy();
        Assert.assertTrue(learningPage.getPageTitle().contains("Digital Literacy"), "Navigation to Digital Literacy failed");
        driver.close();
    }

    @Test(priority = 5)
    public void verifyLibraryNavigation() {
        learningPage.clickLibrary();
        Assert.assertTrue(learningPage.getPageTitle().contains("Library"), "Navigation to Library page failed");
        driver.close();
    }

    @AfterMethod
    public void closeBrowser() {
    	tearDown();
    }
}
