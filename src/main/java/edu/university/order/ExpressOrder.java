package edu.university.order;

import edu.university.domain.Order;
import edu.university.domain.OrderItem;
import edu.university.domain.Status;

import java.util.List;

public class ExpressOrder extends Order {

    private static final double EXTRA_FEE = 20;

    public ExpressOrder(int id, Status status, List<OrderItem> items) {
        super(id, status, items);
    }

    public double getItemsTotal() {
        double sum = 0;
        for (OrderItem item : getOrdercust()) {
            sum += item.getTotal();
        }
        return sum;
    }

    public double getTotalWithDeliveryFee() {
        return getItemsTotal() + EXTRA_FEE;
    }
}