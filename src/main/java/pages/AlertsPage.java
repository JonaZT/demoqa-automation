package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

/**
 * Page Object del módulo Alerts de DemoQA.
 * URL: https://demoqa.com/alerts
 * Cubre TC019.
 */
public class AlertsPage extends BasePage {

    private static final String URL = "https://demoqa.com/alerts";

    @FindBy(id = "alertButton")
    private WebElement btnSimpleAlert;

    @FindBy(id = "confirmButton")
    private WebElement btnConfirmAlert;

    private final By confirmResult = By.id("confirmResult");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(URL);
    }

    public void triggerSimpleAlert() {
        WaitUtils.waitUntilClickable(driver, By.id("alertButton"));
        btnSimpleAlert.click();
    }

    public void acceptAlert() {
        WaitUtils.waitForAlert(driver);
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public String getAlertText() {
        WaitUtils.waitForAlert(driver);
        return driver.switchTo().alert().getText();
    }

    public void triggerConfirmAlert() {
        WaitUtils.waitUntilClickable(driver, By.id("confirmButton"));
        btnConfirmAlert.click();
    }

    public String getConfirmResult() {
        WaitUtils.waitUntilVisible(driver, confirmResult);
        return driver.findElement(confirmResult).getText();
    }
}
