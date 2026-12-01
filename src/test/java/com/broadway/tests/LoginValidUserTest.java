package com.broadway.tests;

import com.broadway.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class LoginValidUserTest extends BaseTest {

    @Test
    @DisplayName("Standard user can log in successfully and lands on the inventory page")
    public void testLoginWithValidUser() {
        // Step 1: Navigate to the login page - already done in BaseTest.setUp()

        // Step 2 & 3: Fill out the login form with valid credentials and submit
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);

        // Step 4: Verify successful login and redirection to the inventory page
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isLoaded(),
                "Expected to be redirected to the inventory page ('/inventory.html') " +
                "with the 'Products' title after a valid login, but that was not the case.");
    }
}
