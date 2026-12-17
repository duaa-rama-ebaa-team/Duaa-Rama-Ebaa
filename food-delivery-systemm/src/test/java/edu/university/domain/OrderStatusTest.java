package edu.university.domain;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OrderStatusTest {

    @Test
    void statusEnumContainsAllExpectedValues() {
        Status[] values = Status.values();

        assertEquals(7, values.length);
        assertNotNull(Status.valueOf("Pending"));
        assertNotNull(Status.valueOf("Confirmed"));
        assertNotNull(Status.valueOf("Preparing"));
        assertNotNull(Status.valueOf("Ready"));
        assertNotNull(Status.valueOf("OutforDelivery"));
        assertNotNull(Status.valueOf("Delivered"));
        assertNotNull(Status.valueOf("Cancelled"));
    }

    @Test
    void orderUpdatesStatusProperly() {
        Order order = new Order(10, Status.Pending, Collections.emptyList());
        assertEquals(Status.Pending, order.getStu());

        order.setStatus(Status.Confirmed);
        assertEquals(Status.Confirmed, order.getStu());

        order.setStatus(Status.Preparing);
        assertEquals(Status.Preparing, order.getStu());

        order.setStatus(Status.Ready);
        assertEquals(Status.Ready, order.getStu());

        order.setStatus(Status.OutforDelivery);
        assertEquals(Status.OutforDelivery, order.getStu());

        order.setStatus(Status.Delivered);
        assertEquals(Status.Delivered, order.getStu());

        order.setStatus(Status.Cancelled);
        assertEquals(Status.Cancelled, order.getStu());
    }
}