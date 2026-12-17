package edu.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {

    @Test
    void menuItemStoresAndReturnsAllFields() {
        Restaurant restaurant = null;
        MenuItem item = new MenuItem(
                101,
                "Margherita Pizza",
                "Main",
                12.5,
                restaurant,
                true
        );

        assertEquals(101, item.getId());
        assertEquals("Margherita Pizza", item.getName());
        assertEquals("Main", item.getType());
        assertEquals(12.5, item.getPrice(), 0.0001);
        assertEquals(restaurant, item.getResu());
        assertTrue(item.getIsAvailable());
    }

    @Test
    void menuItemUnavailableAndToStringContainsValues() {
        MenuItem item = new MenuItem(
                202,
                "Iced Latte",
                "Drink",
                4.0,
                null,
                false
        );

        assertFalse(item.getIsAvailable());

        String text = item.toString();
        assertNotNull(text);
        assertTrue(text.contains("202"));
        assertTrue(text.contains("Iced Latte"));
        assertTrue(text.contains("Drink"));
        assertTrue(text.contains("4.0"));
        assertTrue(text.contains("false"));
    }
}