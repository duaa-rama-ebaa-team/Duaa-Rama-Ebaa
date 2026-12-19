
package edu.university.assignment;

import java.util.List;
import java.util.Optional;
import edu.university.driver.Driver;


public class NearestDriverStrategy implements DriverAssignmentStrategy {
    private final DriverDistanceCalculator distanceCalculator;

    public NearestDriverStrategy() {
        this(new DriverDistanceCalculator());
    }

    public NearestDriverStrategy(DriverDistanceCalculator distanceCalculator) {
        if (distanceCalculator == null) {
            throw new IllegalArgumentException("Distance calculator cannot be null.");
        }
        this.distanceCalculator = distanceCalculator;
    }

    @Override
    public Optional<Driver> selectDriver(List<Driver> drivers, AssignmentRequest request) {
        validateInputs(drivers, request);
        Driver nearest = null;
        double shortestDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver == null || !driver.isAvailable()) {
                continue;
            }
            double distanceToPickup = distanceToPickup(driver, request);
            double completeRouteDistance = distanceToPickup + request.getDeliveryDistanceKm();

            if (driver.canDeliver(completeRouteDistance, request.getOrderWeightKg())
                    && distanceToPickup < shortestDistance) {
                shortestDistance = distanceToPickup;
                nearest = driver;
            }
        }
        return Optional.ofNullable(nearest);
    }

    private double distanceToPickup(Driver driver, AssignmentRequest request) {
        return distanceCalculator.calculateDistance(
                driver, request.getPickupLatitude(), request.getPickupLongitude());
    }

    private void validateInputs(List<Driver> drivers, AssignmentRequest request) {
        if (drivers == null || request == null) {
            throw new IllegalArgumentException("Drivers and request are required.");
        }
    }
}
