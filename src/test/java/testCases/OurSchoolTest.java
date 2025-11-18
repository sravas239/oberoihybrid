package testCases;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.OurSchoolPage;

public class OurSchoolTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.oberoi-is.org/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(priority = 1, description = "Verify navigation to OGC Campus page")
    public void verifyOGCCampusPageNavigation() {
        OurSchoolPage ourSchool = new OurSchoolPage(driver);
        ourSchool.goToOGCCampus();

        String heading = ourSchool.getPageHeading();
        Assert.assertTrue(heading.contains("OGC") || heading.contains("Campus"),
                "❌ OGC Campus page not loaded correctly!");
        System.out.println("✅ Navigated to OGC Campus page successfully");
    }

    @Test(priority = 2, description = "Verify navigation to JVLR Campus page")
    public void verifyJVLRPageNavigation() {
        OurSchoolPage ourSchool = new OurSchoolPage(driver);
        ourSchool.goToJVLRcampus();

        String heading = ourSchool.getPageHeading();
        Assert.assertTrue(heading.contains("JVLR") || heading.contains("Campus"),
                "❌ JVLR Campus page not loaded correctly!");
        System.out.println("✅ Navigated to JVLR Campus page successfully");
    }

    @Test(priority = 3, description = "Verify navigation to Safe School page")
    public void verifySafeSchoolPageNavigation() {
        OurSchoolPage ourSchool = new OurSchoolPage(driver);
        ourSchool.goToSafeSchool();

        String heading = ourSchool.getPageHeading();
        Assert.assertTrue(heading.contains("Safe School"), "❌ Safe School page not loaded correctly!");
        System.out.println("✅ Navigated to Safe School page successfully");
    }

    @Test(priority = 4, description = "Verify navigation to The OIS Community page")
    public void verifyOISCommunityPageNavigation() {
        OurSchoolPage ourSchool = new OurSchoolPage(driver);
        ourSchool.goToOISCommunity();

        String heading = ourSchool.getPageHeading();
        Assert.assertTrue(heading.contains("Community"), "❌ OIS Community page not loaded correctly!");
        System.out.println("✅ Navigated to The OIS Community page successfully");
    }
}

