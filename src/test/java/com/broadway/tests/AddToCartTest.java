package com.broadway.tests;

import com.broadway.pages.CartPage;
import com.broadway.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class AddToCartTest extends BaseTest {

    private static final String ITEM_1 = "Sauce Labs Backpack";
    private static final String ITEM_2 = "Sauce Labs Bike Light";

    @Test
    @DisplayName("Two products added from the inventory page appear correctly in the cart")
    public void testAddMultipleItemsToCart() {
        // Step 1: Log in and navigate to the inventory page
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isLoaded(), "Login did not land on the inventory page.");

        // Step 2: Click "Add to Cart" for two (or more) items
        inventoryPage.addProductToCartByName(ITEM_1);
        inventoryPage.addProductToCartByName(ITEM_2);

        // Intermediate assertion: cart badge on the inventory page should show "2"
        assertEquals(2, inventoryPage.getCartItemCount(),
                "Cart badge did not update to reflect 2 added items.");

        // Step 3: Verify that the products were added to the cart successfully
        CartPage cartPage = inventoryPage.goToCart();
        assertTrue(cartPage.isLoaded(), "Did not navigate to the cart page.");

        assertEquals(2, cartPage.getItemCount(),
                "Cart page does not show the expected number of items (2).");
        assertTrue(cartPage.containsProduct(ITEM_1), "Cart is missing expected item: " + ITEM_1);
        assertTrue(cartPage.containsProduct(ITEM_2), "Cart is missing expected item: " + ITEM_2);
    }
}
