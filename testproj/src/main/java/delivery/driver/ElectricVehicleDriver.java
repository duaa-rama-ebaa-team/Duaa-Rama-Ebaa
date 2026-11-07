

package delivery.driver;

/**
 * Represents an electric vehicle delivery driver.
 * Delivery eligibility depends on battery, distance,
 * availability, and order weight.
 */
public class ElectricVehicleDriver extends Driver {

    private static final double MAX_DISTANCE_KM = 40.0;
    private static final double MAX_WEIGHT_KG = 35.0;
    private static final double SPEED_KMH = 40.0;

    private static final double BATTERY_CONSUMPTION_PER_KM = 2.5;
    private static final double BATTERY_RESERVE = 10.0;

    private double batteryPercentage;

    public ElectricVehicleDriver(
            String driverId,
            String name,
            double latitude,
            double longitude,
            double batteryPercentage) {

        super(driverId, name, latitude, longitude);

        if (!Double.isFinite(batteryPercentage)
                || batteryPercentage < 0
                || batteryPercentage > 100) {

            throw new IllegalArgumentException(
                "Battery must be between 0 and 100."
            );
        }

        this.batteryPercentage = batteryPercentage;
    }

    @Override
    public boolean canDeliver(double distanceKm,
                              double orderWeightKg) {

        if (!Double.isFinite(distanceKm)
                || !Double.isFinite(orderWeightKg)) {
            return false;
        }

        if (!isAvailable()
                || distanceKm <= 0
                || orderWeightKg <= 0
                || distanceKm > MAX_DISTANCE_KM
                || orderWeightKg > MAX_WEIGHT_KG) {

            return false;
        }

        double requiredBattery =
                distanceKm * BATTERY_CONSUMPTION_PER_KM;

        double usableBattery =
                batteryPercentage - BATTERY_RESERVE;

        return usableBattery >= requiredBattery;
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

    /**
     * Recharges the vehicle battery.
     *
     * @param percentage battery percentage to add
     */
    public void rechargeBattery(double percentage) {

        if (!Double.isFinite(percentage) || percentage <= 0) {
            throw new IllegalArgumentException(
                "Recharge percentage must be positive."
            );
        }

        batteryPercentage = Math.min(
            100.0, batteryPercentage + percentage
        );
    }

    public double getBatteryPercentage() {
        return batteryPercentage;
    }
}
