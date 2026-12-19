
package com.fooddelivery.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressOrderTest {

    @Test
    void expressOrderStoresCorrectValues() {
        ExpressOrder order = new ExpressOrder(
                1, OrderStatus.PENDING, 100
        );

        assertEquals(1, order.getId());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(100, order.getTotal());
    }

    @Test
    void expressOrderAddsDeliveryFee() {
        ExpressOrder order = new ExpressOrder(
                2, OrderStatus.CONFIRMED, 100
        );

        assertEquals(120, order.getTotalWithDeliveryFee());
    }

    @Test
    void expressOrderWithZeroTotal() {
        ExpressOrder order = new ExpressOrder(
                3, OrderStatus.PENDING, 0
        );

        assertEquals(20, order.getTotalWithDeliveryFee());
    }
}
