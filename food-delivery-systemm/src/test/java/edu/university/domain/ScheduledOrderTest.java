package edu.university.domain;

import edu.university.order.ScheduledOrder;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class ScheduledOrderTest {

    @Test
    void scheduledOrderStoresCorrectValues() {
        LocalDateTime scheduledTime = LocalDateTime.now().plusDays(1);

        ScheduledOrder order = new ScheduledOrder(
                1, Status.Pending, Collections.emptyList(), scheduledTime
        );

        assertEquals(1, order.getIdOrder());
        assertEquals(Status.Pending, order.getStu());
        assertEquals(scheduledTime, order.getScheduledTime());
    }

    @Test
    void scheduledOrderRejectsNullTime() {
        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(2, Status.Pending, Collections.emptyList(), null)
        );
    }

    @Test
    void scheduledOrderRejectsPastTime() {
        LocalDateTime pastTime = LocalDateTime.now().minusDays(1);

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(3, Status.Pending, Collections.emptyList(), pastTime)
        );
    }

    @Test
    void scheduledOrderRejectsCurrentTime() {
        LocalDateTime currentTime = LocalDateTime.now();

        assertThrows(IllegalArgumentException.class, () ->
                new ScheduledOrder(4, Status.Pending, Collections.emptyList(), currentTime)
        );
    }
}