
package edu.university.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderStatusTest {

    @Test
    void pendingCanGoToConfirmed() {
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.CONFIRMED));
    }

    @Test
    void pendingCannotJumpToDelivered() {
        assertFalse(OrderStatus.PENDING.canTransitionTo(OrderStatus.DELIVERED));
    }

    @Test
    void readyCannotGoBackToPreparing() {
        assertFalse(OrderStatus.READY_FOR_PICKUP.canTransitionTo(OrderStatus.PREPARING));
    }

    @Test
    void deliveredCannotGoAnywhere() {
        for (OrderStatus nextStatus : OrderStatus.values()) {
            assertFalse(OrderStatus.DELIVERED.canTransitionTo(nextStatus));
        }
    }

    @Test
    void pendingCanBeCancelled() {
        assertTrue(OrderStatus.PENDING.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void confirmedCanGoToPreparing() {
        assertTrue(OrderStatus.CONFIRMED.canTransitionTo(OrderStatus.PREPARING));
    }

    @Test
    void preparingCannotBeCancelled() {
        assertFalse(OrderStatus.PREPARING.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void confirmedCanBeCancelled() {
        assertTrue(OrderStatus.CONFIRMED.canTransitionTo(OrderStatus.CANCELLED));
    }

    @Test
    void cannotTransitionToNull() {
        assertFalse(OrderStatus.PENDING.canTransitionTo(null));
    }
}
