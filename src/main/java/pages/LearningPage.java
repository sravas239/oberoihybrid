package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LearningPage {

    WebDriver driver;
    Actions action;

    // ---------- Locators ----------
    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Learning']")
    WebElement learningMenu;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='An IB Continuum school']")
    WebElement ibContinuumLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[contains(text(),'IB PYP (Nursery - Grade 5) at OIS')]")
    WebElement ibPYPLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='IB MYP (Grades 6 - 10) at OIS']")
    WebElement ibMYPLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[contains(text(),'IBDP (Grades 11 - 12) at OIS')]")
    WebElement ibDPLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Science, Technology, Engineering & Maths (STEM)']")
    WebElement stemLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Digital Literacy']")
    WebElement digitalLiteracyLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='OIS Library']")
    WebElement libraryLink;

    // ---------- Constructor ----------
    public LearningPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        action = new Actions(driver);
    }

    // ---------- Reusable Actions ----------
    public void hoverLearningMenu() {
        action.moveToElement(learningMenu).perform();
    }

    public void clickIBContinuum() {
        hoverLearningMenu();
        ibContinuumLink.click();
    }

    public void clickIBPYP() {
        hoverLearningMenu();
        ibPYPLink.click();
    }

    public void clickSTEM() {
        hoverLearningMenu();
        stemLink.click();
    }

    public void clickDigitalLiteracy() {
        hoverLearningMenu();
        digitalLiteracyLink.click();
    }

    public void clickLibrary() {
        hoverLearningMenu();
        libraryLink.click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
