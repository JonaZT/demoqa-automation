package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * Page Object del módulo Buttons de DemoQA.
 * URL: https://demoqa.com/buttons
 * Cubre TC013, TC014, TC015.
 */
public class ButtonsPage extends BasePage {

    private static final String URL = "https://demoqa.com/buttons";

    @FindBy(id = "doubleClickBtn")
    private WebElement btnDoubleClick;

    @FindBy(id = "rightClickBtn")
    private WebElement btnRightClick;

    private final By dynamicClickMsg = By.id("dynamicClickMessage");
    private final By doubleClickMsg  = By.id("doubleClickMessage");
    private final By rightClickMsg   = By.id("rightClickMessage");

    // El botón "Click Me" dinámico no tiene id fijo; se localiza por texto
    private final By btnClickMe = By.xpath("//button[normalize-space()='Click Me']");

    public ButtonsPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(URL);
    }

    public void clickDynamicButton() {
        WaitUtils.waitUntilClickable(driver, btnClickMe);
        driver.findElement(btnClickMe).click();
    }

    public void doubleClickButton() {
        WaitUtils.waitUntilClickable(driver, By.id("doubleClickBtn"));
        new Actions(driver).doubleClick(btnDoubleClick).perform();
    }

    public void rightClickButton() {
        WaitUtils.waitUntilClickable(driver, By.id("rightClickBtn"));
        new Actions(driver).contextClick(btnRightClick).perform();
    }

    public String getDynamicClickMessage() {
        WaitUtils.waitUntilVisible(driver, dynamicClickMsg);
        return driver.findElement(dynamicClickMsg).getText();
    }

    public String getDoubleClickMessage() {
        WaitUtils.waitUntilVisible(driver, doubleClickMsg);
        return driver.findElement(doubleClickMsg).getText();
    }

    public String getRightClickMessage() {
        WaitUtils.waitUntilVisible(driver, rightClickMsg);
        return driver.findElement(rightClickMsg).getText();
    }
}
