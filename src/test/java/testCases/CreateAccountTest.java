package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.RegisterPage;

public class CreateAccountTest extends BaseClass {
	@Test
	public void verifyCreateAccount() {
	    driver.get("https://oberoi-is.org/login");
	    RegisterPage reg = new RegisterPage(driver);

	    // Scroll down to make "Create an account" visible
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0, 600);"); // scroll down

	    // Open registration page
	    reg.openRegistrationPage();

	    // Provide registration details
	    String fname = "Sravani";
	    String lname = "Guduru";
	    String email = "sravani.test@example.com";
	    String reEmail = "sravani.test@example.com";
	    String pwd = "Test@12345";
	    String rePwd = "Test@12345";

	    reg.createAccount(fname, lname, email, reEmail, pwd, rePwd);
	    System.out.println("✅ Registration test executed successfully!");
	}
}