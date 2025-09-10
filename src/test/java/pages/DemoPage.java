package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DemoPage {
    WebDriver driver;

    By nameField = By.name("Name");
    By emailField = By.name("Email");
    By companyField = By.name("Company");
    By submitButton = By.xpath("//button[@type='submit']");

    public DemoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) { driver.findElement(nameField).sendKeys(name); }
    public void enterEmail(String email) { driver.findElement(emailField).sendKeys(email); }
    public void enterCompany(String company) { driver.findElement(companyField).sendKeys(company); }
    public void clickSubmit() { driver.findElement(submitButton).click(); }
}
