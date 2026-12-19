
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
            validateItem(item, "Invalid order item", "Invalid quantity");
            total += item.getTotal();
        }
        return total;
    }

    public Order placeOrder(int id, List<OrderItem> items) {
        Order order = null;
        if (items != null && !items.isEmpty()) {
            for (OrderItem item : items) {
                if (item != null && item.getMenuItem() != null) {
                    if (item.getQuantity() > 0) {
                        if (!item.getMenuItem().getIsAvailable()) {
                            throw new IllegalArgumentException("Menu item is not available");
                        }
                    } else {
                        throw new IllegalArgumentException("Quantity must be greater than zero");
                    }
                } else {
                    throw new IllegalArgumentException("Invalid order item");
                }
            }
            order = new Order(id, OrderStatus.PENDING, items);
            orderRepository.add(order);
        } else {
            throw new IllegalArgumentException("Order cannot be empty");
        }
        return order;
    }

    private static void validateItem(OrderItem item, String invalidItemMessage, String invalidQuantityMessage) {
        if (item == null || item.getMenuItem() == null) {
            throw new IllegalArgumentException(invalidItemMessage);
        }
        if (item.getQuantity() <= 0) {
            throw new IllegalArgumentException(invalidQuantityMessage);
        }
    }
}
