package com.broadway.tests;

import com.broadway.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class FilterProductsTest extends BaseTest {

    @Test
    @DisplayName("Products can be filtered by Name (Z to A) and by Price (low to high)")
    public void testFilterByNameDescendingThenPriceAscending() {
        // Log in first, since filtering happens on the inventory page
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);
        InventoryPage inventoryPage = new InventoryPage(driver);
        assertTrue(inventoryPage.isLoaded(), "Login did not land on the inventory page.");

        // Step 1: Navigate to the inventory page - already there after login

        // Step 2: Apply a filter for Name (descending / Z to A)
        inventoryPage.sortBy("za");

        // Step 3: Verify that the item listings are updated according to the applied filter
        List<String> namesDescending = inventoryPage.getProductNamesInOrder();
        List<String> expectedDescending = new ArrayList<>(namesDescending);
        expectedDescending.sort(Comparator.reverseOrder());
        assertEquals(expectedDescending, namesDescending,
                "Product names were not sorted in descending (Z to A) order.");

        // Step 4: Apply a filter for Price (Low to High)
        inventoryPage.sortBy("lohi");

        // Step 5: Verify that the item listings are updated according to the applied filter
        List<Double> pricesAscending = inventoryPage.getProductPricesInOrder();
        List<Double> expectedAscending = new ArrayList<>(pricesAscending);
        expectedAscending.sort(Comparator.naturalOrder());
        assertEquals(expectedAscending, pricesAscending,
                "Product prices were not sorted in ascending (low to high) order.");
    }
}
