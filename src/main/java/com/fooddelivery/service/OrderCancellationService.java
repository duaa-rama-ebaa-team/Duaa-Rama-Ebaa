
package com.fooddelivery.service;

import com.fooddelivery.domain.Order;
import com.fooddelivery.domain.OrderStatus;
import com.fooddelivery.exception.OrderNotCancellableException;

public class OrderCancellationService {

    public void cancelOrder(Order order) {

        if (order == null) {
            throw new OrderNotCancellableException("Order cannot be null");
        }

        if (order.getStatus() != OrderStatus.PENDING &&
                order.getStatus() != OrderStatus.CONFIRMED) {
            throw new OrderNotCancellableException("Order cannot be cancelled");
        }

        order.setStatus(OrderStatus.CANCELLED);
    }
}
