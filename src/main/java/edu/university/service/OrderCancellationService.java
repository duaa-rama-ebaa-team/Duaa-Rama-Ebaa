
package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.OrderStatus;
import edu.university.exception.OrderNotCancellableException;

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
