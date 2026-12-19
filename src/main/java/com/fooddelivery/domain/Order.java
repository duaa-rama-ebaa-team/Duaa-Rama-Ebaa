
package com.fooddelivery.domain;

public class Order {

    private int idOrder;
    private OrderStatus status;
    private double total;

    public Order(int idOrder, OrderStatus status, double total) {
        this.idOrder = idOrder;
        this.status = status;
        this.total = total;
    }

    public int getId() {
        return idOrder;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getTotal() {
        return total;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
