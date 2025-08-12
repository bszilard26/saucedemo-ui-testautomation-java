package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Model class for the Login page
 * Encapsulates all login page elements and actions
 * Follows the Page Object design pattern for maintainable test automation
 */
public class LoginPage {

    /** WebDriver instance for interacting with the browser */
    private WebDriver driver;

    /**
     * Constructor to initialize the LoginPage with WebDriver
     *
     * @param driver - WebDriver instance to control the browser
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page element locators - using private access for encapsulation

    /** Locator for the username input field */
    private By usernameField = By.id("user-name");

    /** Locator for the password input field */
    private By passwordField = By.id("password");

    /** Locator for the login submit button */
    private By loginButton = By.id("login-button");

    /** Locator for error message displayed on failed login attempts */
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    /**
     * Performs login action with provided credentials
     * Enters username and password, then clicks the login button
     *
     * @param username - the username to enter in the username field
     * @param password - the password to enter in the password field
     */
    public void login(String username, String password) {
        // Clear and enter username
        driver.findElement(usernameField).sendKeys(username);

        // Clear and enter password
        driver.findElement(passwordField).sendKeys(password);

        // Click the login button to submit the form
        driver.findElement(loginButton).click();
    }

    /**
     * Retrieves the error message text displayed on login failure
     * Used for validation in test assertions
     *
     * @return String containing the error message text, empty string if no error
     */
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}