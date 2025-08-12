package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

/**
 * Base test class providing common setup and teardown functionality
 * Should be extended by all test classes to ensure consistent test environment
 * Manages WebDriver lifecycle using TestNG annotations
 */
public class BaseTest {

    /** WebDriver instance available to all extending test classes */
    protected WebDriver driver;

    /**
     * Setup method executed before each test method
     * Initializes WebDriver and navigates to the application URL
     * Uses @BeforeMethod to ensure fresh browser session for each test
     */
    @BeforeMethod
    public void setup() {
        // Get WebDriver instance from DriverFactory (singleton pattern)
        driver = DriverFactory.getDriver();

        // Navigate to the application under test
        driver.get("https://www.saucedemo.com/");
    }

    /**
     * Teardown method executed after each test method
     * Closes browser and cleans up WebDriver resources
     * Uses @AfterMethod to ensure proper cleanup regardless of test outcome
     */
    @AfterMethod
    public void teardown() {
        // Close browser and terminate driver process
        DriverFactory.quitDriver();
    }
}