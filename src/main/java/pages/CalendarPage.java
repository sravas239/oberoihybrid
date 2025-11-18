package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CalendarPage {

    WebDriver driver;

    public CalendarPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Calendar Title
    @FindBy(xpath = "//h2[contains(text(),'Academic Calendar')]")
    private WebElement calendarHeader;

    // Example: Verify a month (July 2025)
    @FindBy(xpath = "//div[contains(@class,'month-name') and contains(text(),'July 2025')]")
    private WebElement july2025;

    // Holiday legend
    @FindBy(xpath = "//span[text()='Public Holiday']")
    private WebElement publicHolidayLegend;

    // Example day element (Aug 15 – Independence Day)
    @FindBy(xpath = "//div[contains(@class,'month')]//span[text()='15']")
    private WebElement date15;

    // Scroll target
    @FindBy(xpath = "//div[contains(text(),'IMPORTANT DATES')]")
    private WebElement importantDatesSection;


    //=============== METHODS ==========================

    public boolean verifyCalendarHeader() {
        return calendarHeader.isDisplayed();
    }

    public boolean verifyMonthVisible() {
        return july2025.isDisplayed();
    }

    public boolean verifyPublicHolidayLegend() {
        return publicHolidayLegend.isDisplayed();
    }

    public boolean verifySpecificDate() {
        return date15.isDisplayed();
    }

    public WebElement getImportantDatesSection() {
        return importantDatesSection;
    }

}
