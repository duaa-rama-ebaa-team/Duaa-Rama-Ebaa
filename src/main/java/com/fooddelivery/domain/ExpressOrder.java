package com.fooddelivery.domain;

public class ExpressOrder extends Order {

    private double extraFee = 20;

    public ExpressOrder(int id, OrderStatus status, double total) {
        super(id, status, total);
    }

    public double getTotalWithDeliveryFee() {
        return getTotal() + extraFee;
    }
}