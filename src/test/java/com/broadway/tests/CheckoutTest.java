package com.broadway.tests;

import com.broadway.pages.CartPage;
import com.broadway.pages.CheckoutCompletePage;
import com.broadway.pages.CheckoutStepOnePage;
import com.broadway.pages.CheckoutStepTwoPage;
import com.broadway.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class CheckoutTest extends BaseTest {

    private static final String ITEM_NAME = "Sauce Labs Onesie";
    private static final String FIRST_NAME = "Sakar";
    private static final String LAST_NAME = "Thapaliya";
    private static final String POSTAL_CODE = "44600";

    @Test
    @DisplayName("Valid user can complete checkout end-to-end and receive an order confirmation")
    public void testCompleteCheckoutFlow() {
        // Setup: log in and add an item so the cart is not empty
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isLoaded(), "Login did not land on the inventory page.");
        inventoryPage.addProductToCartByName(ITEM_NAME);

        // Step 1: Navigate to the cart page
        CartPage cartPage = inventoryPage.goToCart();
        assertTrue(cartPage.isLoaded(), "Did not navigate to the cart page.");
        assertTrue(cartPage.containsProduct(ITEM_NAME), "Cart does not contain the expected item.");

        // Step 2: Proceed to the checkout process
        CheckoutStepOnePage stepOne = cartPage.clickCheckout();
        assertTrue(stepOne.isLoaded(), "Did not navigate to Checkout Step One (billing info).");

        // Step 3: Fill in the necessary billing and shipping information
        // (SauceDemo's single checkout form uses First Name / Last Name / Zip-Postal Code)
        stepOne.fillBillingInfo(FIRST_NAME, LAST_NAME, POSTAL_CODE);

        // Step 4: Complete the checkout process
        CheckoutStepTwoPage stepTwo = stepOne.clickContinue();
        assertTrue(stepTwo.isLoaded(), "Did not navigate to Checkout Step Two (order overview).");
        assertTrue(stepTwo.getItemCount() >= 1, "Order overview does not show the expected item(s).");

        CheckoutCompletePage completePage = stepTwo.clickFinish();

        // Step 5: Verify that the checkout is successful and an order confirmation is received
        assertTrue(completePage.isLoaded(), "Did not navigate to the Checkout Complete page.");

        String expectedHeader = "Thank you for your order!";
        assertTrue(completePage.getConfirmationHeaderText().equalsIgnoreCase(expectedHeader),
                "Confirmation header did not match. Expected: '" + expectedHeader +
                "', Actual: '" + completePage.getConfirmationHeaderText() + "'");
    }
}
