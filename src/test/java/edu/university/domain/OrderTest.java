package edu.university.domain;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private final Restaurant restaurant = new Restaurant("R", 1, true);
    private final MenuItem pizza = new MenuItem(1, "Pizza", "Food", 50, restaurant, true);

    @Test
    void totalIsCalculatedFromItems() {
        Order order = new Order(5, OrderStatus.PENDING,
                Arrays.asList(new OrderItem(pizza, 2), new OrderItem(pizza, 1)));

        assertEquals(150, order.getTotal(), 0.001);
        assertEquals(2, order.getOrdercust().size());
    }

    @Test
    void emptyItemsGiveZeroTotal() {
        Order order = new Order(6, OrderStatus.PENDING, Collections.<OrderItem>emptyList());
        assertEquals(0, order.getTotal(), 0.001);
    }

    @Test
    void readyMadeTotalIsReturnedAsIs() {
        Order order = new Order(7, OrderStatus.CONFIRMED, 75.5);
        assertEquals(75.5, order.getTotal(), 0.001);
        assertTrue(order.getOrdercust().isEmpty());
    }

    @Test
    void gettersAndSettersWork() {
        Order order = new Order(8, OrderStatus.PENDING, 10);

        assertEquals(8, order.getId());
        assertEquals(8, order.getIdOrder());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(OrderStatus.PENDING, order.getStu());

        order.setStatus(OrderStatus.CONFIRMED);
        order.setRestaurant(restaurant);
        order.setDeliveryAddress("Nablus");
        order.setDeliveryDistanceKm(3.5);
        order.setAssignedDriver("Sami");

        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        assertEquals(restaurant, order.getRestaurant());
        assertEquals("Nablus", order.getDeliveryAddress());
        assertEquals(3.5, order.getDeliveryDistanceKm(), 0.001);
        assertEquals("Sami", order.getAssignedDriver());
    }
}
