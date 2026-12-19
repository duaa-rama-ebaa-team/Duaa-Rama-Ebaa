
package com.fooddelivery.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ScheduledOrderTest {

    @Test
    void scheduledOrderStoresCorrectValues() {
        LocalDateTime scheduledTime = LocalDateTime.now().plusDays(1);

        ScheduledOrder order = new ScheduledOrder(
                1, OrderStatus.PENDING, 100, scheduledTime
        );

        assertEquals(1, order.getId());
        assertEquals(OrderStatus.PENDING, order.getStatus());
        assertEquals(100, order.getTotal());
        assertEquals(scheduledTime, order.getScheduledTime());
    }

    @Test
    void scheduledOrderRejectsNullTime() {
        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(2, OrderStatus.PENDING, 100, null)
        );
    }

    @Test
    void scheduledOrderRejectsPastTime() {
        LocalDateTime pastTime = LocalDateTime.now().minusDays(1);

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(3, OrderStatus.PENDING, 100, pastTime)
        );
    }

    @Test
    void scheduledOrderRejectsCurrentTime() {
        LocalDateTime currentTime = LocalDateTime.now();

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(4, OrderStatus.PENDING, 100, currentTime)
        );
    }
}
