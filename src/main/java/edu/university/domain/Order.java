package edu.university.domain;

import java.util.LinkedList;
import java.util.List;

public class Order {

    private final int idOrder;
    private OrderStatus status;
    private final List<OrderItem> items;
    private final double fixedTotal;
    private Restaurant restaurant;
    private String deliveryAddress;
    private double deliveryDistanceKm;
    private String assignedDriver;

    /** Order built from menu items; the total is calculated from the items. */
    public Order(int idOrder, OrderStatus status, List<OrderItem> items) {
        this.idOrder = idOrder;
        this.items = new LinkedList<>(items);
        this.status = status;
        this.fixedTotal = 0;
    }

    /** Order built with a ready-made total (used by Standard/Express/Scheduled orders). */
    public Order(int idOrder, OrderStatus status, double total) {
        this.idOrder = idOrder;
        this.items = new LinkedList<>();
        this.status = status;
        this.fixedTotal = total;
    }

    public int getId() {
        return idOrder;
    }

    public int getIdOrder() {
        return getId();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public OrderStatus getStu() {
        return getStatus();
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotal() {
        if (items.isEmpty()) {
            return fixedTotal;
        }
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }

    public List<OrderItem> getOrdercust() {
        return items;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public double getDeliveryDistanceKm() {
        return deliveryDistanceKm;
    }

    public void setDeliveryDistanceKm(double deliveryDistanceKm) {
        this.deliveryDistanceKm = deliveryDistanceKm;
    }

    public String getAssignedDriver() {
        return assignedDriver;
    }

    public void setAssignedDriver(String assignedDriver) {
        this.assignedDriver = assignedDriver;
    }
}
