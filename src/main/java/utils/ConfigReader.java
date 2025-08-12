package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class for reading configuration properties
 * Supports both property file and environment variable configuration
 * Follows singleton pattern with static initialization
 */
public class ConfigReader {

    /** Properties object to store configuration key-value pairs */
    private static Properties properties = new Properties();

    /**
     * Static initialization block
     * Loads configuration properties from file during class loading
     * This ensures properties are loaded once when the class is first accessed
     */
    static {
        try {
            // Create file input stream for the configuration file
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");

            // Load properties from the file into the Properties object
            properties.load(fis);
        } catch (IOException e) {
            // Print stack trace if file cannot be read or found
            // Consider using a logger in production code
            e.printStackTrace();
        }
    }

    /**
     * Retrieves configuration value by key
     * First checks environment variables, then falls back to properties file
     * This allows environment-specific overrides of configuration values
     *
     * @param key - the configuration key to retrieve
     * @return String value from environment variable or properties file, null if not found
     */
    public static String get(String key) {
        // Check for environment variable first (converts key to uppercase)
        String env = System.getenv(key.toUpperCase());

        // Return environment variable if exists, otherwise return property file value
        return env != null ? env : properties.getProperty(key);
    }
}