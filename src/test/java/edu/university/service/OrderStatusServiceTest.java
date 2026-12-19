package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.Status;
import edu.university.exception.InvalidStatusTransitionException;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OrderStatusServiceTest {

    private final OrderStatusService service = new OrderStatusService();

    private Order createOrder(Status status) {
        return new Order(1, status, Collections.emptyList());
    }

    @Test
    void canTransitionValidAndInvalidPaths() {
        assertTrue(service.canTransition(Status.Pending, Status.Confirmed));
        assertTrue(service.canTransition(Status.Pending, Status.Cancelled));
        assertTrue(service.canTransition(Status.Confirmed, Status.Preparing));
        assertTrue(service.canTransition(Status.Confirmed, Status.Cancelled));
        assertTrue(service.canTransition(Status.Preparing, Status.Ready));
        assertTrue(service.canTransition(Status.Ready, Status.OutforDelivery));
        assertTrue(service.canTransition(Status.OutforDelivery, Status.Delivered));

        assertFalse(service.canTransition(Status.Pending, Status.Delivered));
        assertFalse(service.canTransition(Status.Delivered, Status.Pending));
        assertFalse(service.canTransition(Status.Cancelled, Status.Confirmed));
        assertFalse(service.canTransition(null, Status.Confirmed));
    }

    @Test
    void updateStatusSucceedsForValidTransition() {
        Order order = createOrder(Status.Pending);

        service.updateStatus(order, Status.Confirmed);

        assertEquals(Status.Confirmed, order.getStu());
    }

    @Test
    void updateStatusThrowsIllegalArgumentWhenOrderOrStatusIsNull() {
        Order order = createOrder(Status.Pending);

        assertThrows(IllegalArgumentException.class,
                () -> service.updateStatus(null, Status.Confirmed));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateStatus(order, null));
    }

    @Test
    void updateStatusThrowsWhenOrderIsDelivered() {
        Order order = createOrder(Status.Delivered);

        assertThrows(InvalidStatusTransitionException.class,
                () -> service.updateStatus(order, Status.Cancelled));
    }

    @Test
    void updateStatusThrowsWhenTransitionIsNotAllowed() {
        Order order = createOrder(Status.Pending);

        assertThrows(InvalidStatusTransitionException.class,
                () -> service.updateStatus(order, Status.Delivered));
    }
}