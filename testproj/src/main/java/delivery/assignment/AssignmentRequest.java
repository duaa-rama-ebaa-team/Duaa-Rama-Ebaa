
package delivery.assignment;




/**
 * Immutable data required to assign a driver to an order.
 */
public class AssignmentRequest {
    private final double pickupLatitude;
    private final double pickupLongitude;
    private final double deliveryDistanceKm;
    private final double orderWeightKg;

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

    public double getPickupLatitude() { return pickupLatitude; }
    public double getPickupLongitude() { return pickupLongitude; }
    public double getDeliveryDistanceKm() { return deliveryDistanceKm; }
    public double getOrderWeightKg() { return orderWeightKg; }
}
