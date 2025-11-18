package testCases;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.CalendarPage;
import utilities.TestUtil;

public class CalendarTest extends BaseClass {

    @Test
    public void verifyCalendarPageElements() throws Exception {

        CalendarPage cp = new CalendarPage(driver);

        test.info("Navigating to Calendar page");
        driver.get("https://www.oberoi-is.org/quick-links/calendar");

        test.info("Scrolling down the page");
        TestUtil.scrollDown(driver, 1500); // Scroll down
        test.pass("Scroll completed successfully");
        Thread.sleep(2000);
    }
}
