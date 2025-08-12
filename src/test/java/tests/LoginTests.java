package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import testdata.UserData;
import utils.ConfigReader;

/**
 * Test class for login functionality
 * Contains data-driven tests for various login scenarios
 */
public class LoginTests extends BaseTest {

    /**
     * Data provider for login test scenarios
     * Provides test data for both valid and invalid login attempts
     *
     * @return Object[][] containing username, password, and expected success status
     */
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                // Valid login scenarios
                {UserData.STANDARD_USER, UserData.PASSWORD, true},

                // Invalid login scenarios
                {UserData.LOCKED_OUT_USER, UserData.PASSWORD, false},    // locked out user
                {UserData.STANDARD_USER, UserData.INVALID_PASSWORD, false}, // wrong password

                // Empty field test cases
                {"", UserData.PASSWORD, false},           // empty username
                {UserData.STANDARD_USER, "", false},     // empty password
                {"", "", false}                          // both fields empty
        };
    }

    /**
     * Data-driven test method for login functionality
     * Tests various login scenarios including valid credentials, invalid credentials, and empty fields
     *
     * @param username - the username to test with
     * @param password - the password to test with
     * @param isSuccess - expected outcome (true for successful login, false for failure)
     */
    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, boolean isSuccess) {
        // Initialize login page
        LoginPage loginPage = new LoginPage(driver);

        // Perform login action
        loginPage.login(username, password);

        // Verify expected outcome
        if (isSuccess) {
            // For successful login, verify user is redirected to inventory page
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        } else {
            // For failed login, verify error message is displayed
            Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
        }
    }
}