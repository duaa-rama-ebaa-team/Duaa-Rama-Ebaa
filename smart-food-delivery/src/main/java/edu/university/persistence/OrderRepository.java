package edu.university.persistence;

import edu.university.domain.Order;

import java.util.Optional;

public interface OrderRepository
{
    void add(Order order);

    Optional<Order> findById(int id);
}