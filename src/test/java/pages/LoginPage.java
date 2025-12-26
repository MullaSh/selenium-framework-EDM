package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class LoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // LOGIN LOCATORS
    By usernameField = By.id("ContentDefault_Login1_txtUserName");
    By passwordField = By.id("ContentDefault_Login1_txtPassword");
    By loginButton   = By.id("ctl00_ContentDefault_Login1_btnLogin_input");

    // === LOGIN ACTIONS ===
    public void enterUsername(String username) {
        log.info("Type username");
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        log.info("Type password");
        type(passwordField, password);
    }

    public void clickButtonLogin() {
        log.info("Clicking Login Button");
        click(loginButton);
    }
}

