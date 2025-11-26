package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class YoutubeTest extends BaseTest {
    @Test
    public void searchAndCheckHeader() throws InterruptedException {
        driver.get("https://www.youtube.com/");

        Thread.sleep(2000);

        WebElement searchInput = null;
        try {
            searchInput = driver.findElement(By.cssSelector("input#search"));
        } catch (Exception e) {
            searchInput = driver.findElement(By.cssSelector("input[name='search_query'], input[type='search']"));
        }

        searchInput.click();
        searchInput.sendKeys("computer");
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(2500);

        boolean headerDisplayed;
        try {
            headerDisplayed = driver.findElement(By.tagName("ytd-masthead")).isDisplayed();
        } catch (Exception e) {
            headerDisplayed = driver.findElement(By.cssSelector("#logo, yt-icon-button")).isDisplayed();
        }

        Assertions.assertTrue(headerDisplayed, "YouTube header / masthead should be displayed after search");
        System.out.println("Testul YouTube a trecut cu succes!");
    }
}
