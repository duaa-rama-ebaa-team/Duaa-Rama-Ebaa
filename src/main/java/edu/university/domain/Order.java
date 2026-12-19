package edu.university.domain;

import java.util.LinkedList;
import java.util.List;

/**
 * Represents an order in the Smart Food Delivery System.
 * <p>
 * An order contains a list of order items, a status,
 * a restaurant, delivery address, delivery distance,
 * and the assigned driver.
 * </p>
 *
 * @author Duaa Omar
 * @version 1.0
 */
public class Order {

    /** Unique identifier for the order. */
    private int idOrder;

    /** Current status of the order. */
    private Status status;

    /** List of items included in the order. */
    private List<OrderItem> items;

    /** Restaurant that will prepare the order. */
    private Restaurant restaurant;

    /** Delivery address of the customer. */
    private String deliveryAddress;

    /** Delivery distance in kilometers. */
    private double deliveryDistanceKm;

    /** Name of the driver assigned to this order. */
    private String assignedDriver;

    /**
     * Creates a new order with id, status, and items.
     *
     * @param idOrder the unique id of the order
     * @param status  the initial status of the order
     * @param items   the list of order items
     */
    public Order(int idOrder, Status status, List<OrderItem> items) {
        this.idOrder = idOrder;
        this.items = new LinkedList<>(items);
        this.status = status;
    }

    /**
     * Returns the id of the order.
     *
     * @return the order id
     */
    public int getIdOrder() {
        return idOrder;
    }

    /**
     * Returns the current status of the order.
     *
     * @return the order status
     */
    public Status getStu() {
        return status;
    }

    /**
     * Sets the status of the order.
     *
     * @param status the new status of the order
     */
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Returns the list of order items.
     *
     * @return the list of order items
     */
    public List<OrderItem> getOrdercust() {
        return items;
    }

    /**
     * Returns the restaurant of this order.
     *
     * @return the restaurant
     */
    public Restaurant getRestaurant() {
        return restaurant;
    }

    /**
     * Sets the restaurant for this order.
     *
     * @param restaurant the restaurant
     */
    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    /**
     * Returns the delivery address.
     *
     * @return the delivery address
     */
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    /**
     * Sets the delivery address.
     *
     * @param deliveryAddress the delivery address
     */
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Returns the delivery distance in kilometers.
     *
     * @return the delivery distance in kilometers
     */
    public double getDeliveryDistanceKm() {
        return deliveryDistanceKm;
    }

    /**
     * Sets the delivery distance in kilometers.
     *
     * @param deliveryDistanceKm the delivery distance in kilometers
     */
    public void setDeliveryDistanceKm(double deliveryDistanceKm) {
        this.deliveryDistanceKm = deliveryDistanceKm;
    }

    /**
     * Returns the assigned driver.
     *
     * @return the assigned driver
     */
    public String getAssignedDriver() {
        return assignedDriver;
    }

    /**
     * Sets the assigned driver.
     *
     * @param assignedDriver the assigned driver
     */
    public void setAssignedDriver(String assignedDriver) {
        this.assignedDriver = assignedDriver;
    }
}
