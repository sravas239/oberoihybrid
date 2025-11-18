package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.ContactUsPage;

public class ContactUsTest extends BaseClass {

    @Test
    public void verifyContactUsPage() {
        driver.get("https://oberoi-is.org/contact-us-link");

        ContactUsPage cup = new ContactUsPage(driver);

        Assert.assertTrue(cup.validateContactUsPage(), "Contact Us header missing");
        Assert.assertTrue(cup.validateOGCCampus(), "OGC Campus section missing");
        Assert.assertTrue(cup.validateAdmissionsEmail(), "Email ID not visible");
    }
}
