package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.AdmissionsPage;

public class AdmissionsTest extends BaseClass {

    AdmissionsPage admissionsPage;

    @BeforeMethod
    public void setUpBrowser() {
        admissionsPage = new AdmissionsPage(driver);
    }

    @Test(priority = 1)
    public void verifyAdmissionsProcessNavigation() {
        admissionsPage.clickAdmissionsProcess();
        Assert.assertTrue(admissionsPage.getPageTitle().contains("Admissions Process"),
                "Admissions Process page NOT opened!");
    }

    @Test(priority = 2)
    public void verifyInquireApplyNavigation() {
        admissionsPage.clickInquireApply();
        Assert.assertTrue(admissionsPage.getPageTitle().contains("Inquire"),
                "Inquire/Apply page NOT opened!");
    }

    @Test(priority = 3)
    public void verifyFAQsNavigation() {
        admissionsPage.clickFAQs();
        Assert.assertTrue(admissionsPage.getPageTitle().contains("FAQ"),
                "FAQs page NOT opened!");
    }

    @Test(priority = 4)
    public void verifySchoolServicesNavigation() {
        admissionsPage.clickSchoolServices();
        Assert.assertTrue(admissionsPage.getPageTitle().contains("School Services"),
                "School Services page NOT opened!");
    }

    @AfterMethod
    public void tearDownBrowser() {
        tearDown();
    }
}
