package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdmissionsPage {

    WebDriver driver;
    Actions action;

    // Constructor
    public AdmissionsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        action = new Actions(driver);
    }

    // ==============================
    // 🔹 Locators
    // ==============================
    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Admissions']")
    WebElement admissionsMenu;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Admissions Process']")
    WebElement admissionsProcessLink;

    @FindBy(xpath = "//section[@id='fsEl_1736']//li[5]//div[1]//div[1]//ul[1]//li[2]//a[1]")
    WebElement inquireApplyLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='FAQs']")
    WebElement faqLink;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='School Services']")
    WebElement schoolServicesLink;

    // ==============================
    // 🔹 Reusable Methods
    // ==============================

    public void hoverAdmissionsMenu() {
        action.moveToElement(admissionsMenu).perform();
    }

    public void clickAdmissionsProcess() {
        hoverAdmissionsMenu();
        admissionsProcessLink.click();
    }

    public void clickInquireApply() {
        hoverAdmissionsMenu();
        inquireApplyLink.click();
    }

    public void clickFAQs() {
        hoverAdmissionsMenu();
        faqLink.click();
    }

    public void clickSchoolServices() {
        hoverAdmissionsMenu();
        schoolServicesLink.click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
