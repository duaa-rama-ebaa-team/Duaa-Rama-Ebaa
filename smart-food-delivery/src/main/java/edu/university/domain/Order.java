package edu.university.domain;

import java.util.LinkedList;
import java.util.List;

public class Order {

    private int idOrder;
    private Status status;
    private List<OrderItem> items;
    private Restaurant restaurant;
    private String deliveryAddress;
    private double deliveryDistanceKm;
    private String assignedDriver;

    public Order(int idOrder, Status status, List<OrderItem> items) {
        this.idOrder = idOrder;
        this.items = new LinkedList<>(items);
        this.status = status;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public Status getStu() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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