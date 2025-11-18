package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WorkingAtOISPage {

    WebDriver driver;

    // 🔹 Constructor
    public WorkingAtOISPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // 🔹 Locators
    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Working at OIS']")
    private WebElement workingAtOISMenu;

    @FindBy(xpath = "//li[@role='menuitem']//a[normalize-space()='Current Openings']")
    private WebElement currentOpeningsOption;

    @FindBy(xpath = "//section[@id='fsEl_1736']//li[4]//div[1]//div[1]//ul[1]//li[2]//a[1]")
    private WebElement workingInMumbaiOption;

    // 🔹 Actions
    public void hoverOnWorkingAtOIS() {
        Actions act = new Actions(driver);
        act.moveToElement(workingAtOISMenu).perform();
    }

    public void clickCurrentOpenings() {
        hoverOnWorkingAtOIS();
        currentOpeningsOption.click();
    }

    public void clickWorkingInMumbai() {
        hoverOnWorkingAtOIS();
        workingInMumbaiOption.click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}

