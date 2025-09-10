package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.HomePage;

public class DemoFormTest extends BaseTest {

    @Test
    public void testDemoForm() {
        driver.get("https://www.paperflite.com"); // Replace with your URL

        HomePage homePage = new HomePage(driver);

        // Click on Request Demo
        homePage.clickRequestDemo();

        // Add further form filling/assertions here
        System.out.println("Request Demo clicked successfully.");
    }
}
