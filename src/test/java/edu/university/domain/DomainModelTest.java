package edu.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DomainModelTest {

    @Test
    void restaurantConstructorsSetDefaults() {
        Restaurant basic = new Restaurant("Sushi", 15, true);
        assertEquals("Sushi", basic.getName());
        assertEquals(15, basic.getId());
        assertTrue(basic.getIsOpen());
        assertEquals(10.0, basic.getDeliveryZoneKm(), 0.001);
        assertEquals(0.0, basic.getMinOrderValue(), 0.001);

        Restaurant custom = new Restaurant("Pizza", 17, false, 7.5, 20);
        assertEquals(7.5, custom.getDeliveryZoneKm(), 0.001);
        assertEquals(20, custom.getMinOrderValue(), 0.001);
        assertFalse(custom.getIsOpen());

        Restaurant empty = new Restaurant();
        assertTrue(empty.getName() == null);
        assertTrue(basic.toString().contains("Sushi"));
    }

    @Test
    void menuItemExposesItsData() {
        Restaurant restaurant = new Restaurant("R", 1, true);
        MenuItem item = new MenuItem(10, "Burger", "food", 30.5, restaurant, true);

        assertEquals(10, item.getId());
        assertEquals("Burger", item.getName());
        assertEquals("food", item.getType());
        assertEquals(30.5, item.getPrice(), 0.001);
        assertEquals(restaurant, item.getResu());
        assertTrue(item.getIsAvailable());
        assertTrue(item.toString().contains("Burger"));
    }

    @Test
    void orderItemCalculatesItsTotal() {
        MenuItem item = new MenuItem(1, "Pizza", "food", 20, new Restaurant("R", 1, true), true);
        OrderItem orderItem = new OrderItem(item, 3);

        assertEquals(item, orderItem.getMenuItem());
        assertEquals(3, orderItem.getQuantity());
        assertEquals(60, orderItem.getTotal(), 0.001);
    }

    @Test
    void userExposesItsData() {
        User user = new User(1, "manager", "secret", Role.Manager);

        assertEquals(1, user.getId());
        assertEquals("manager", user.getUsername());
        assertEquals("secret", user.getPassword());
        assertEquals(Role.Manager, user.getRole());
        assertEquals(2, Role.values().length);
    }
}
