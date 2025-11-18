package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver ldriver) {
        this.driver = ldriver;
        PageFactory.initElements(ldriver, this);
    }

    // Page Elements
    @FindBy(xpath="//input[@id='fsLoginUsernameCheckField1144']")
    WebElement usernameField;
    
    @FindBy(xpath = "//input[@value='Next']")
    WebElement NextBuutton;

    @FindBy(xpath = "//input[@id='fsLoginPasswordField1144']")
    WebElement passwordField;

    @FindBy(xpath="//input[@value='Login']")
    WebElement loginButton;

   
    // Actions
    public void login(String username, String password) {
        usernameField.clear();
        usernameField.sendKeys(username);
        NextBuutton.click();
        passwordField.clear();
        passwordField.sendKeys(password);
        loginButton.click();
    }

    public void openCreateAccount() {
    	 NextBuutton.click();
    	loginButton.click();
    }
}
