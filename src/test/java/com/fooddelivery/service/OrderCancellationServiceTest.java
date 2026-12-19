
package com.fooddelivery.service;

import com.fooddelivery.domain.Order;
import com.fooddelivery.domain.OrderStatus;
import com.fooddelivery.exception.OrderNotCancellableException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderCancellationServiceTest {

    private final OrderCancellationService service =
            new OrderCancellationService();

    @Test
    void cancelPendingOrder() {
        Order order = new Order(1, OrderStatus.PENDING, 100);

        service.cancelOrder(order);

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void cancelConfirmedOrder() {
        Order order = new Order(2, OrderStatus.CONFIRMED, 100);

        service.cancelOrder(order);

        assertEquals(OrderStatus.CANCELLED, order.getStatus());
    }

    @Test
    void cannotCancelPreparingOrder() {
        Order order = new Order(3, OrderStatus.PREPARING, 100);

        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(order));
    }

    @Test
    void cannotCancelDeliveredOrder() {
        Order order = new Order(4, OrderStatus.DELIVERED, 100);

        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(order));
    }

    @Test
    void cannotCancelNullOrder() {
        assertThrows(OrderNotCancellableException.class,
                () -> service.cancelOrder(null));
    }
}
