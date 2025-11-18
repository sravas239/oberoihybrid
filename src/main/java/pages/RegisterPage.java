package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver ldriver) {
        this.driver = ldriver;
        PageFactory.initElements(driver, this);
    }

    // Page Elements
    @FindBy(xpath = "//a[normalize-space()='Create New Account']")
    WebElement createAccountLink;
    @FindBy(xpath="//input[@id='fsLoginNewFirstNameField1144']") WebElement firstName;
    @FindBy(xpath="//input[@id='fsLoginNewLastNameField1144']") WebElement lastName;
    @FindBy(xpath = "//input[@id='fsLoginNewEmailField1144']") WebElement email;
    @FindBy(xpath = "//input[@id='fsLoginNewVerifyEmailField1144']") WebElement verifyEmail;
    @FindBy(xpath= "//input[@id='fsLoginNewPasswordField1144']") WebElement password;
    @FindBy(xpath = "//input[@id='fsLoginNewVerifyPasswordField1144']") WebElement verifyPassword;
    @FindBy(xpath = "//button[@class='fsLoginNewContinue fsStyleUpdateButton']") WebElement continueBtn;
    @FindBy(xpath = "//button[@class='fsLoginNewCancel fsStyleDefaultButton']") WebElement cancelBtn;

    // Methods
    public void createAccount(String fname, String lname, String mail, String reMail, String pwd, String rePwd) {
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        email.sendKeys(mail);
        verifyEmail.sendKeys(reMail);
        password.sendKeys(pwd);
        verifyPassword.sendKeys(rePwd);
        continueBtn.click();
    }

    

    public void openRegistrationPage() {
        createAccountLink.click();
    }

}

