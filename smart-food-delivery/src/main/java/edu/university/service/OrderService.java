
package edu.university.service;

import edu.university.domain.*;
import edu.university.persistence.OrderRepository;

import java.util.List;

public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        if (orderRepository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }

        this.orderRepository = orderRepository;
    }

    public double calculateTotal(List<OrderItem> items) {

        if (items == null) {
            throw new IllegalArgumentException("Items cannot be null");
        }

        double total = 0;

        for (OrderItem item : items) {

            if (item == null || item.getMenuItem() == null) {
                throw new IllegalArgumentException("Invalid order item");
            }

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Invalid quantity");
            }

            total += item.getTotal();
        }

        return total;
    }

    public Order PlaceOrder(int id, List<OrderItem> items) {

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                    "Order cannot be empty"
            );
        }

        for (OrderItem item : items) {

            if (item == null || item.getMenuItem() == null) {
                throw new IllegalArgumentException(
                        "Invalid order item"
                );
            }

            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than zero"
                );
            }

            if (!item.getMenuItem().getIsAvailable()) {
                throw new IllegalArgumentException(
                        "Menu item is not available"
                );
            }
        }

        Order order = new Order(id, Status.Pending, items);

        orderRepository.add(order);

        return order;
    }


}
