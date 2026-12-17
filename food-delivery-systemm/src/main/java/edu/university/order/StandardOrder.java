package edu.university.order;

import edu.university.domain.Order;
import edu.university.domain.OrderItem;
import edu.university.domain.Status;

import java.util.List;

public class StandardOrder extends Order {

    public StandardOrder(int id, Status status, List<OrderItem> items) {
        super(id, status, items);
    }
}