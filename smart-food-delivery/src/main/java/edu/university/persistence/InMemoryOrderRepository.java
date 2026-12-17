package edu.university.persistence;

import edu.university.domain.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryOrderRepository implements OrderRepository {

    private List<Order> orders = new ArrayList<Order>();

    public InMemoryOrderRepository() {
    }

    @Override
    public void add(Order order) {
        orders.add(order);
    }

    @Override
    public Optional<Order> findById(int id) {
        for (Order order : orders) {
            if (order.getIdOrder() == id) {
                return Optional.of(order);
            }
        }
        return Optional.empty();
    }
}