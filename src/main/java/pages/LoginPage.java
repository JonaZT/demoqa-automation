package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.WaitUtils;

/**
 * Page Object del módulo Login de DemoQA.
 * URL: https://demoqa.com/login
 */
public class LoginPage extends BasePage {

    private static final String URL = "https://demoqa.com/login";

    @FindBy(id = "userName")
    private WebElement inputUsername;

    @FindBy(id = "password")
    private WebElement inputPassword;

    @FindBy(id = "login")
    private WebElement btnLogin;

    @FindBy(id = "newUser")
    private WebElement btnNewUser;

    private final By errorMessage = By.id("name");
    private final By profileHeader = By.id("userName-value");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(URL);
    }

    public void enterUsername(String username) {
        WaitUtils.waitUntilVisible(driver, By.id("userName"));
        inputUsername.clear();
        inputUsername.sendKeys(username);
    }

    public void enterPassword(String password) {
        inputPassword.clear();
        inputPassword.sendKeys(password);
    }

    public void clickLogin() {
        WaitUtils.waitUntilClickable(driver, By.id("login"));
        btnLogin.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public boolean isLoggedIn() {
        try {
            WaitUtils.waitUntilVisible(driver, profileHeader);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        WaitUtils.waitUntilVisible(driver, errorMessage);
        return driver.findElement(errorMessage).getText();
    }

    public boolean isUsernameBorderRed() {
        String borderColor = inputUsername.getCssValue("border-color");
        return borderColor.contains("rgb(220, 53, 69)") || borderColor.contains("red");
    }
}
