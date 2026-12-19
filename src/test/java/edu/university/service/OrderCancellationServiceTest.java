package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.Status;
import edu.university.exception.OrderNotCancellableException;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class OrderCancellationServiceTest {

    private final OrderCancellationService service =
            new OrderCancellationService();

    @Test
    void cancelPendingOrder() {
        Order order = new Order(1, Status.Pending, Collections.emptyList());

        service.cancelOrder(order);

        assertEquals(Status.Cancelled, order.getStu());
    }

    @Test
    void cancelConfirmedOrder() {
        Order order = new Order(2, Status.Confirmed, Collections.emptyList());

        service.cancelOrder(order);

        assertEquals(Status.Cancelled, order.getStu());
    }

    @Test
    void cannotCancelPreparingOrder() {
        Order order = new Order(3, Status.Preparing, Collections.emptyList());

        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(order));
    }

    @Test
    void cannotCancelDeliveredOrder() {
        Order order = new Order(4, Status.Delivered, Collections.emptyList());

        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(order));
    }

    @Test
    void cannotCancelNullOrder() {
        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(null));
    }
}