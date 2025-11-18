package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import pages.AboutUsPage;

public class AboutUsTest {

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

    @Test(priority = 1, description = "Verify navigation to About OIS page")
    public void verifyAboutOISPageNavigation() {
        AboutUsPage aboutPage = new AboutUsPage(driver);
        aboutPage.goToAboutOIS();

        String heading = aboutPage.getPageHeading();
        Assert.assertTrue(heading.contains("About OIS"), "❌ About OIS page not loaded correctly!");
        System.out.println("✅ Navigated to About OIS page successfully");
    }

    @Test(priority = 2, description = "Verify navigation to Vision, Mission and Values page")
    public void verifyVisionMissionPageNavigation() {
        AboutUsPage aboutPage = new AboutUsPage(driver);
        aboutPage.goToVisionMission();

        String heading = aboutPage.getPageHeading();
        Assert.assertTrue(heading.contains("Vision") || heading.contains("Mission"),
                "❌ Vision, Mission and Values page not loaded correctly!");
        System.out.println("✅ Navigated to Vision, Mission and Values page successfully");
    }

    @Test(priority = 3, description = "Verify navigation to Our Governing Board page")
    public void verifyGoverningBoardPageNavigation() {
        AboutUsPage aboutPage = new AboutUsPage(driver);
        aboutPage.goToGoverningBoard();

        String heading = aboutPage.getPageHeading();
        Assert.assertTrue(heading.contains("Governing Board"), "❌ Governing Board page not loaded correctly!");
        System.out.println("✅ Navigated to Governing Board page successfully");
    }

    @Test(priority = 4, description = "Verify navigation to Accreditation page")
    public void verifyAccreditationPageNavigation() {
        AboutUsPage aboutPage = new AboutUsPage(driver);
        aboutPage.goToAccreditation();

        String heading = aboutPage.getPageHeading();
        Assert.assertTrue(heading.contains("Accreditation"), "❌ Accreditation page not loaded correctly!");
        System.out.println("✅ Navigated to Accreditation page successfully");
    }
}
