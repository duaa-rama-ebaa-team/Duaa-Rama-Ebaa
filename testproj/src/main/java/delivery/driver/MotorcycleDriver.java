

package delivery.driver;

/**
 * Represents a motorcycle delivery driver.
 * Suitable for medium-distance deliveries.
 */
public class MotorcycleDriver extends Driver {

    private static final double MAX_DISTANCE_KM = 20.0;
    private static final double MAX_WEIGHT_KG = 15.0;
    private static final double SPEED_KMH = 35.0;

    public MotorcycleDriver(String driverId, String name,
                            double latitude, double longitude) {

        super(driverId, name, latitude, longitude);
    }

    @Override
    public boolean canDeliver(double distanceKm,
                              double orderWeightKg) {

        if (!Double.isFinite(distanceKm)
                || !Double.isFinite(orderWeightKg)) {
            return false;
        }

        return isAvailable()
                && distanceKm > 0
                && orderWeightKg > 0
                && distanceKm <= MAX_DISTANCE_KM
                && orderWeightKg <= MAX_WEIGHT_KG;
    }

    @Override
    public double estimateDeliveryTime(double distanceKm) {

        if (!Double.isFinite(distanceKm) || distanceKm <= 0) {
            throw new IllegalArgumentException(
                "Distance must be positive and finite."
            );
        }

        return (distanceKm / SPEED_KMH) * 60.0;
    }
}
