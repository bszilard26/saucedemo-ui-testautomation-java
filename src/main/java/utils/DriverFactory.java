package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Factory class for WebDriver management
 * Implements singleton pattern to ensure only one driver instance exists
 * Handles driver initialization and cleanup
 */
public class DriverFactory {

    /** Static WebDriver instance - shared across all tests */
    private static WebDriver driver;

    /**
     * Creates or returns existing WebDriver instance
     * Uses lazy initialization - driver is created only when first requested
     *
     * @return WebDriver instance (ChromeDriver)
     */
    public static WebDriver getDriver() {
        // Check if driver instance already exists
        if (driver == null) {
            // Setup ChromeDriver using WebDriverManager (handles driver binary management)
            WebDriverManager.chromedriver().setup();

            // Create new ChromeDriver instance
            driver = new ChromeDriver();

            // Maximize browser window for consistent test execution
            driver.manage().window().maximize();
        }

        // Return the driver instance (new or existing)
        return driver;
    }

    /**
     * Closes the browser and cleans up WebDriver resources
     * Sets driver reference to null to allow garbage collection
     * Should be called after test execution is complete
     */
    public static void quitDriver() {
        // Check if driver exists before attempting to quit
        if (driver != null) {
            // Close browser and terminate driver process
            driver.quit();

            // Reset driver reference to null for next test session
            driver = null;
        }
    }
}