package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AccessibilityPage {

    private WebDriver driver;

    public AccessibilityPage(WebDriver driver) {
        this.driver = driver;
    }

    // ✅ Method 1
    public List<WebElement> getAllImages() {
        return driver.findElements(By.tagName("img"));
    }

    // ✅ Method 2
    public boolean verifyAltText(WebElement image) {
        String altText = image.getAttribute("alt");
        return (altText != null && !altText.trim().isEmpty());
    }
}
