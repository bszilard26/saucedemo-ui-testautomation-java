package testdata;

import utils.ConfigReader;

/**
 * Test data class containing user credentials for login testing
 * Centralizes all user-related test data to ensure consistency across tests
 * Uses ConfigReader to fetch sensitive data from configuration files
 */
public class UserData {

    /** Valid username retrieved from configuration file or environment variable */
    public static final String STANDARD_USER = ConfigReader.get("username");

    /** Valid password retrieved from configuration file or environment variable */
    public static final String PASSWORD = ConfigReader.get("password");

    /** Hardcoded username for testing locked out user scenario */
    public static final String LOCKED_OUT_USER = "locked_out_user";

    /** Invalid password constant for testing authentication failure scenarios */
    public static final String INVALID_PASSWORD = "wrong_pass";
}