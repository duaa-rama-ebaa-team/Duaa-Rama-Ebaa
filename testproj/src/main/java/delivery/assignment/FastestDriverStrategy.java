
package delivery.assignment;

import java.util.List;
import java.util.Optional;
import delivery.driver.Driver;

/**
 * Selects the eligible driver with the lowest estimated total route time.
 * The estimate uses configured average speeds and does not model traffic.
 */
public class FastestDriverStrategy implements DriverAssignmentStrategy {
    private final DriverDistanceCalculator distanceCalculator;

    public FastestDriverStrategy() {
        this(new DriverDistanceCalculator());
    }

    public FastestDriverStrategy(DriverDistanceCalculator distanceCalculator) {
        if (distanceCalculator == null) {
            throw new IllegalArgumentException("Distance calculator cannot be null.");
        }
        this.distanceCalculator = distanceCalculator;
    }

    @Override
    public Optional<Driver> selectDriver(List<Driver> drivers, AssignmentRequest request) {
        if (drivers == null || request == null) {
            throw new IllegalArgumentException("Drivers and request are required.");
        }

        Driver fastest = null;
        double shortestTime = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver == null || !driver.isAvailable()) {
                continue;
            }
            double distanceToPickup = distanceCalculator.calculateDistance(
                    driver, request.getPickupLatitude(), request.getPickupLongitude());
            double completeRouteDistance = distanceToPickup + request.getDeliveryDistanceKm();

            if (!driver.canDeliver(completeRouteDistance, request.getOrderWeightKg())) {
                continue;
            }

            double estimatedTime = driver.estimateDeliveryTime(completeRouteDistance);
            if (estimatedTime < shortestTime) {
                shortestTime = estimatedTime;
                fastest = driver;
            }
        }
        return Optional.ofNullable(fastest);
    }
}
