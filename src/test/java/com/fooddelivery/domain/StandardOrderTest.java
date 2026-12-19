
package com.fooddelivery.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StandardOrderTest {

    @Test
    void standardOrderStoresCorrectValues() {
        StandardOrder order = new StandardOrder(
                1, OrderStatus.PENDING, 100
        );

        assertEquals(1, order.getId());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(100, order.getTotal());
    }

    @Test
    void standardOrderStatusCanBeChanged() {
        StandardOrder order = new StandardOrder(
                2, OrderStatus.PENDING, 150
        );

        order.setStatus(OrderStatus.CONFIRMED);

        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
    }
}
