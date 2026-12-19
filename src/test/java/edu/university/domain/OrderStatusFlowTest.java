package edu.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderStatusFlowTest {

    @Test
    void happyPathCanBeFollowedStepByStep() {
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.CONFIRMED));
        assertTrue(OrderStatus.CONFIRMED.canTransitionTo(OrderStatus.PREPARING));
        assertTrue(OrderStatus.PREPARING.canTransitionTo(OrderStatus.READY_FOR_PICKUP));
        assertTrue(OrderStatus.READY_FOR_PICKUP.canTransitionTo(OrderStatus.OUT_FOR_DELIVERY));
        assertTrue(OrderStatus.OUT_FOR_DELIVERY.canTransitionTo(OrderStatus.DELIVERED));
    }

    @Test
    void stepsCannotBeSkippedOrReversed() {
        assertFalse(OrderStatus.CONFIRMED.canTransitionTo(OrderStatus.DELIVERED));
        assertFalse(OrderStatus.PREPARING.canTransitionTo(OrderStatus.OUT_FOR_DELIVERY));
        assertFalse(OrderStatus.READY_FOR_PICKUP.canTransitionTo(OrderStatus.CANCELLED));
        assertFalse(OrderStatus.OUT_FOR_DELIVERY.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void cancelledCannotGoAnywhere() {
        for (OrderStatus next : OrderStatus.values()) {
            assertFalse(OrderStatus.CANCELLED.canTransitionTo(next));
        }
    }
}
