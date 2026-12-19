package edu.university.domain;

/**
 * Represents a restaurant in the Smart Food Delivery System.
 * <p>
 * A restaurant has a name, a unique id, and an open status.
 * It also has a delivery zone in kilometers and a minimum
 * order value for delivery.
 * </p>
 *
 * @author Duaa Omar
 * @version 1.0
 */
public class Restaurant {

    /** Name of the restaurant. */
    private String name;

    /** Unique identifier for the restaurant. */
    private int id;

    /** True if the restaurant is open, false otherwise. */
    private boolean isOpen;

    /** Delivery zone of the restaurant in kilometers. Default is 10.0 km. */
    private double deliveryZoneKm = 10.0;

    /** Minimum order value required for delivery. Default is 0.0. */
    private double minOrderValue = 0.0;

    /**
     * Creates a restaurant with name, id, and open status.
     * Delivery zone and minimum order value use default values.
     *
     * @param name   the name of the restaurant
     * @param id     the unique id of the restaurant
     * @param isOpen true if the restaurant is open, false otherwise
     */
    public Restaurant(String name, int id, boolean isOpen) {
        this.name = name;
        this.id = id;
        this.isOpen = isOpen;
    }

    /**
     * Creates a restaurant with full details.
     *
     * @param name          the name of the restaurant
     * @param id            the unique id of the restaurant
     * @param isOpen        true if the restaurant is open, false otherwise
     * @param deliveryZoneKm delivery zone in kilometers
     * @param minOrderValue minimum order value for delivery
     */
    public Restaurant(String name, int id, boolean isOpen,
                      double deliveryZoneKm, double minOrderValue) {
        this(name, id, isOpen);
        this.deliveryZoneKm = deliveryZoneKm;
        this.minOrderValue = minOrderValue;
    }

    /**
     * Creates an empty restaurant.
     * Used when the restaurant details will be set later.
     */
    public Restaurant() {
    }

    /**
     * Returns a text representation of the restaurant.
     *
     * @return a string containing the restaurant name, id, and open status
     */
    @Override
    public String toString() {
        return "Restaurant{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", isOpen=" + isOpen +
                '}';
    }

    /**
     * Returns the id of the restaurant.
     *
     * @return the restaurant id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the name of the restaurant.
     *
     * @return the restaurant name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns whether the restaurant is open.
     *
     * @return true if open, false otherwise
     */
    public boolean getIsOpen() {
        return isOpen;
    }

    /**
     * Returns the delivery zone in kilometers.
     *
     * @return the delivery zone in kilometers
     */
    public double getDeliveryZoneKm() {
        return deliveryZoneKm;
    }

    /**
     * Returns the minimum order value for delivery.
     *
     * @return the minimum order value
     */
    public double getMinOrderValue() {
        return minOrderValue;
    }
}
