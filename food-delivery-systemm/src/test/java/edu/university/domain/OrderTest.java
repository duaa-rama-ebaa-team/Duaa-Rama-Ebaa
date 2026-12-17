package edu.university.domain;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void orderConstructorAndInitialGettersWork() {
        List<OrderItem> initialItems = Collections.emptyList();
        Order order = new Order(10, Status.Pending, initialItems);

        assertEquals(10, order.getIdOrder());
        assertEquals(Status.Pending, order.getStu());
        assertNotNull(order.getOrdercust());
        assertTrue(order.getOrdercust().isEmpty());
        assertNull(order.getRestaurant());
        assertNull(order.getDeliveryAddress());
        assertEquals(0.0, order.getDeliveryDistanceKm(), 0.0001);
        assertNull(order.getAssignedDriver());
    }

    @Test
    void orderSettersUpdateAllFieldsProperly() {
        Order order = new Order(20, Status.Pending, Collections.emptyList());

        order.setStatus(Status.Confirmed);
        order.setRestaurant(null);
        order.setDeliveryAddress("Nablus - Rafidia");
        order.setDeliveryDistanceKm(5.5);
        order.setAssignedDriver("Ahmad");

        assertEquals(Status.Confirmed, order.getStu());
        assertNull(order.getRestaurant());
        assertEquals("Nablus - Rafidia", order.getDeliveryAddress());
        assertEquals(5.5, order.getDeliveryDistanceKm(), 0.0001);
        assertEquals("Ahmad", order.getAssignedDriver());
    }
}