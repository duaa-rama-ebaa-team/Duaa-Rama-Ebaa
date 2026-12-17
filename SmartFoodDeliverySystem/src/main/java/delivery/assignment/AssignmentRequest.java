package edu.university.assignment;

/**
 * Represents a request to assign a driver to an order
 * in the Smart Food Delivery System.
 * <p>
 * The request contains the pickup location coordinates,
 * the delivery distance in kilometers, and the weight
 * of the order in kilograms. These values are used
 * by the assignment logic to choose the best driver.
 * </p>
 *
 * @author Duaa Omar
 * @version 1.0
 */
public class AssignmentRequest {

    /** Latitude of the pickup location, between -90 and 90. */
    private final double pickupLatitude;

    /** Longitude of the pickup location, between -180 and 180. */
    private final double pickupLongitude;

    /** Delivery distance in kilometers. Must be positive. */
    private final double deliveryDistanceKm;

    /** Weight of the order in kilograms. Must be positive. */
    private final double orderWeightKg;

    /**
     * Creates a new assignment request.
     *
     * @param pickupLatitude     latitude of pickup location, -90 to 90
     * @param pickupLongitude    longitude of pickup location, -180 to 180
     * @param deliveryDistanceKm delivery distance in kilometers, must be positive
     * @param orderWeightKg      order weight in kilograms, must be positive
     * @throws IllegalArgumentException if coordinates are invalid,
     *                                  or if distance or weight are not positive and finite
     */
    public AssignmentRequest(double pickupLatitude, double pickupLongitude,
                             double deliveryDistanceKm, double orderWeightKg) {
        if (!Double.isFinite(pickupLatitude) || !Double.isFinite(pickupLongitude)
                || pickupLatitude < -90 || pickupLatitude > 90
                || pickupLongitude < -180 || pickupLongitude > 180) {
            throw new IllegalArgumentException("Invalid pickup coordinates.");
        }
        if (!Double.isFinite(deliveryDistanceKm) || deliveryDistanceKm <= 0
                || !Double.isFinite(orderWeightKg) || orderWeightKg <= 0) {
            throw new IllegalArgumentException(
                    "Delivery distance and order weight must be positive and finite.");
        }
        this.pickupLatitude = pickupLatitude;
        this.pickupLongitude = pickupLongitude;
        this.deliveryDistanceKm = deliveryDistanceKm;
        this.orderWeightKg = orderWeightKg;
    }

    /**
     * Returns the pickup latitude.
     *
     * @return the pickup latitude
     */
    public double getPickupLatitude() { return pickupLatitude; }

    /**
     * Returns the pickup longitude.
     *
     * @return the pickup longitude
     */
    public double getPickupLongitude() { return pickupLongitude; }

    /**
     * Returns the delivery distance in kilometers.
     *
     * @return the delivery distance in kilometers
     */
    public double getDeliveryDistanceKm() { return deliveryDistanceKm; }

    /**
     * Returns the order weight in kilograms.
     *
     * @return the order weight in kilograms
     */
    public double getOrderWeightKg() { return orderWeightKg; }
}
