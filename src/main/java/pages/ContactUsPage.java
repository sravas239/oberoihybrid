package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {

    WebDriver driver;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//h1[contains(text(),'CONTACT US')]")
    WebElement contactUsHeader;

    @FindBy(xpath="//section[@id='fsEl_3315']//h2[@class='fsElementTitle']")
    WebElement ogcCampusHeader;

    @FindBy(xpath="//section[@id='fsEl_3317']//h2[@class='fsElementTitle']")
    WebElement admissionsEmail;

    public boolean validateContactUsPage() {
        return contactUsHeader.isDisplayed();
    }

    public boolean validateOGCCampus() {
        return ogcCampusHeader.isDisplayed();
    }

    public boolean validateAdmissionsEmail() {
        return admissionsEmail.isDisplayed();
    }
}
