package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class AboutUsPage {

    WebDriver driver;
    WebDriverWait wait;

    public AboutUsPage(WebDriver ldriver) {
        this.driver = ldriver;
        this.wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
        PageFactory.initElements(ldriver, this);
    }

    // Main Menu
    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[1]/a")
    WebElement aboutOISMenu;

    // Submenu links
    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[1]/div/div/ul/li[1]/a")
    WebElement aboutOISLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[1]/div/div/ul/li[2]/a")
    WebElement visionMissionLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[1]/div/div/ul/li[3]/a")
    WebElement governingBoardLink;

    @FindBy(xpath = "//*[@id=\"fsEl_1763\"]/div/nav/ul/li[1]/div/div/ul/li[4]/a")
    WebElement accreditationLink;

    // Page Titles
    @FindBy(xpath = "//h1")
    WebElement pageHeading;

    // Action method for menu hover
    private void hoverOverAboutUs() {
        Actions actions = new Actions(driver);
        wait.until(ExpectedConditions.visibilityOf(aboutOISMenu));
        actions.moveToElement(aboutOISMenu).perform();
    }

    // Navigation methods
    public void goToAboutOIS() {
        hoverOverAboutUs();
        wait.until(ExpectedConditions.elementToBeClickable(aboutOISLink));
        aboutOISLink.click();
    }

    public void goToVisionMission() {
        hoverOverAboutUs();
        wait.until(ExpectedConditions.elementToBeClickable(visionMissionLink));
        visionMissionLink.click();
    }

    public void goToGoverningBoard() {
        hoverOverAboutUs();
        wait.until(ExpectedConditions.elementToBeClickable(governingBoardLink));
        governingBoardLink.click();
    }

    public void goToAccreditation() {
        hoverOverAboutUs();
        wait.until(ExpectedConditions.elementToBeClickable(accreditationLink));
        accreditationLink.click();
    }

    // Get page heading text
    public String getPageHeading() {
        wait.until(ExpectedConditions.visibilityOf(pageHeading));
        return pageHeading.getText();
    }
}
