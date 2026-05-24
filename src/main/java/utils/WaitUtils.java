package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Métodos reutilizables de espera explícita.
 * Nunca usar Thread.sleep() — usar estos métodos.
 */
public class WaitUtils {

    private static final int DEFAULT_TIMEOUT = 10;

    private WaitUtils() {}

    public static WebDriverWait getWait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
    }

    public static WebElement waitUntilVisible(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitUntilClickable(WebDriver driver, By locator) {
        return getWait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitUntilInvisible(WebDriver driver, By locator) {
        getWait(driver).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static String waitUntilTextPresent(WebDriver driver, By locator, String text) {
        getWait(driver).until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        return driver.findElement(locator).getText();
    }

    public static void waitForAlert(WebDriver driver) {
        getWait(driver).until(ExpectedConditions.alertIsPresent());
    }
}
