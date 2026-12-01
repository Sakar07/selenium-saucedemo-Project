package com.broadway.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class LoginInvalidUserTest extends BaseTest {

    @Test
    @DisplayName("Locked-out user sees an error message and stays on the login page")
    public void testLoginWithLockedOutUser() {
        // Step 1: Navigate to the Login page - already done in BaseTest.setUp()

        // Step 2 & 3: Fill out the login form with invalid (locked-out) user details and submit
        loginPage.loginAs(LOCKED_USERNAME, VALID_PASSWORD);

        // Step 4: Verify that an appropriate error message is displayed
        assertTrue(loginPage.isErrorMessageDisplayed(),
                "Expected an error message to be displayed for a locked-out user, but none was shown.");

        String actualError = loginPage.getErrorMessageText();
        String expectedError = "Epic sadface: Sorry, this user has been locked out.";
        assertEquals(expectedError, actualError,
                "Error message text did not match the expected 'locked out' message.");

        // Additional assertion: the user must remain on the login page (no navigation to inventory)
        assertTrue(loginPage.isOnLoginPage(),
                "User should remain on the login page after a failed login attempt.");
    }
}
