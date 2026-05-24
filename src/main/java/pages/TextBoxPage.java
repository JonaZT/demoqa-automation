package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * Page Object del módulo Text Box de DemoQA.
 * URL: https://demoqa.com/text-box
 */
public class TextBoxPage extends BasePage {

    private static final String URL = "https://demoqa.com/text-box";

    @FindBy(id = "userName")
    private WebElement inputFullName;

    @FindBy(id = "userEmail")
    private WebElement inputEmail;

    @FindBy(id = "currentAddress")
    private WebElement inputCurrentAddress;

    @FindBy(id = "permanentAddress")
    private WebElement inputPermanentAddress;

    @FindBy(id = "submit")
    private WebElement btnSubmit;

    private final By outputName    = By.id("name");
    private final By outputEmail   = By.id("email");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(URL);
    }

    public void fillForm(String name, String email, String current, String permanent) {
        WaitUtils.waitUntilVisible(driver, By.id("userName"));
        inputFullName.sendKeys(name);
        inputEmail.sendKeys(email);
        inputCurrentAddress.sendKeys(current);
        inputPermanentAddress.sendKeys(permanent);
    }

    public void submit() {
        WaitUtils.waitUntilClickable(driver, By.id("submit"));
        btnSubmit.click();
    }

    public String getOutputName() {
        WaitUtils.waitUntilVisible(driver, outputName);
        return driver.findElement(outputName).getText();
    }

    public String getOutputEmail() {
        WaitUtils.waitUntilVisible(driver, outputEmail);
        return driver.findElement(outputEmail).getText();
    }

    public boolean isEmailHighlightedRed() {
        String borderColor = inputEmail.getCssValue("border-color");
        return borderColor.contains("rgb(220, 53, 69)");
    }
}
