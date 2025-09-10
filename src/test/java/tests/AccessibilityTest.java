package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccessibilityPage;

import java.util.List;

public class AccessibilityTest extends BaseTest {

    @Test
    public void testAltTextForImages() {
        driver.get("https://www.paperflite.com"); // Replace with your URL

        AccessibilityPage accessibilityPage = new AccessibilityPage(driver);
        List<WebElement> images = accessibilityPage.getAllImages();

        boolean allHaveAltText = true;

        for (WebElement img : images) {
            if (!accessibilityPage.verifyAltText(img)) {
                allHaveAltText = false;
                System.out.println("Image missing alt text: " + img.getAttribute("src"));
            }
        }

        Assert.assertTrue(allHaveAltText, "Some images are missing alt text!");
    }
}

