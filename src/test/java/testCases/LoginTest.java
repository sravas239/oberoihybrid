package testCases;

import base.BaseClass;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLoginWithValidCredentials() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        // Hardcoded credentials (you can replace with data-driven input)
        String username = "sravani.test@example.com";
        JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0, 600);"); // scroll down
        String password = "Test@123";
        Thread.sleep(5000);

        // Perform login
        loginPage.login(username, password);

        // You can add assertions here based on expected result
        System.out.println("Login test executed successfully for user: " + username);
    }
}

