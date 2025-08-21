package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By searchBox = By.xpath("//input[contains(@placeholder,'Search') and @type='text']");

    public void searchRestaurant(String query) {
        try {
            // Wait for search box to appear
            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
            input.sendKeys(query);
            input.sendKeys(Keys.ENTER);
        } catch (TimeoutException e) {
            System.out.println("Search box not found in time: " + e.getMessage());
        }
    }
}