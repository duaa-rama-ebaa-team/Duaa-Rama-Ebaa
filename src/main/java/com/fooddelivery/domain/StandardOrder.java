package com.fooddelivery.domain;

public class StandardOrder extends Order {

    public StandardOrder(int id, OrderStatus status, double total) {
        super(id, status, total);
    }
}