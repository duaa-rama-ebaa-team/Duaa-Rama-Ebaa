package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.Status;
import edu.university.exception.OrderNotCancellableException;

public class OrderCancellationService {

    public void cancelOrder(Order order) {

        if (order == null) {
            throw new OrderNotCancellableException("Order cannot be null");
        }

        if (order.getStu() != Status.Pending &&
                order.getStu() != Status.Confirmed) {
            throw new OrderNotCancellableException("Order cannot be cancelled");
        }

        order.setStatus(Status.Cancelled);
    }
}