package pages;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class OurSchoolPage {

    WebDriver driver;
    WebDriverWait wait;

    public OurSchoolPage(WebDriver ldriver) {
        this.driver = ldriver;
        this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
        PageFactory.initElements(ldriver, this);
    }

    // Main menu element
    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[2]/a")
    WebElement ourSchoolMenu;

    // Submenu links
    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[2]/div/div/ul/li[1]/a")
    WebElement ogcCampusLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[2]/div/div/ul/li[2]/a")
    WebElement jvlrCampusLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[2]/div/div/ul/li[3]/a")
    WebElement safeSchoolLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[2]/div/div/ul/li[4]/a")
    WebElement oisCommunityLink;

    // Page Heading
    @FindBy(xpath = "//h1")
    WebElement pageHeading;

    // Hover action on main menu
    private void hoverOverOurSchool() {
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.visibilityOf(ourSchoolMenu));
        actions.moveToElement(ourSchoolMenu).perform();
    }

    // Navigation methods
    public void goToOGCCampus() {
        hoverOverOurSchool();
        wait.until(ExpectedConditions.elementToBeClickable(ogcCampusLink));
        ogcCampusLink.click();
    }

    public void goToJVLRcampus() {
        hoverOverOurSchool();
        wait.until(ExpectedConditions.elementToBeClickable(jvlrCampusLink));
        jvlrCampusLink.click();
    }

    public void goToSafeSchool() {
        hoverOverOurSchool();
        wait.until(ExpectedConditions.elementToBeClickable(safeSchoolLink));
        safeSchoolLink.click();
    }

    public void goToOISCommunity() {
        hoverOverOurSchool();
        wait.until(ExpectedConditions.elementToBeClickable(oisCommunityLink));
        oisCommunityLink.click();
    }

    // Fetch the current page heading
    public String getPageHeading() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }
}
