package edu.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    @Test
    void defaultConstructorSetsDefaultValues() {
        Restaurant restaurant = new Restaurant();

        assertEquals(0, restaurant.getId());
        assertNull(restaurant.getName());
        assertFalse(restaurant.getIsOpen());
        assertEquals(10.0, restaurant.getDeliveryZoneKm(), 0.0001);
        assertEquals(0.0, restaurant.getMinOrderValue(), 0.0001);
    }

    @Test
    void threeArgConstructorSetsFieldsAndDefaults() {
        Restaurant restaurant = new Restaurant("Al-Salam Grill", 7, true);

        assertEquals(7, restaurant.getId());
        assertEquals("Al-Salam Grill", restaurant.getName());
        assertTrue(restaurant.getIsOpen());
        assertEquals(10.0, restaurant.getDeliveryZoneKm(), 0.0001);
        assertEquals(0.0, restaurant.getMinOrderValue(), 0.0001);

        String text = restaurant.toString();
        assertNotNull(text);
        assertTrue(text.contains("Al-Salam Grill"));
        assertTrue(text.contains("7"));
        assertTrue(text.contains("true"));
    }

    @Test
    void fiveArgConstructorSetsAllCustomValues() {
        Restaurant restaurant = new Restaurant("Golden Bite", 15, false, 6.5, 25.0);

        assertEquals(15, restaurant.getId());
        assertEquals("Golden Bite", restaurant.getName());
        assertFalse(restaurant.getIsOpen());
        assertEquals(6.5, restaurant.getDeliveryZoneKm(), 0.0001);
        assertEquals(25.0, restaurant.getMinOrderValue(), 0.0001);
    }
}