package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class DuckDuckGoTest extends BaseTest {
    @Test
    public void duckDuckGoHeaderTest() {
        driver.get("https://duckduckgo.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input[name='q']")
                )
        );

        searchInput.sendKeys("computer");
        searchInput.submit();

        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("header")
                )
        );

        Assertions.assertTrue(header.isDisplayed());
        System.out.println("Testul DuckDuckGo a trecut cu succes!");
    }

}
