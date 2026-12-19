

package edu.university.driver;


public abstract class Driver {

    private final String driverId;
    private final String name;

    private boolean available;

    private double currentLatitude;
    private double currentLongitude;

    
    public Driver(String driverId, String name,
                  double latitude, double longitude) {

        if (driverId == null || driverId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Driver ID cannot be empty."
            );
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Driver name cannot be empty."
            );
        }

        validateCoordinates(latitude, longitude);

        this.driverId = driverId;
        this.name = name;
        this.currentLatitude = latitude;
        this.currentLongitude = longitude;
        this.available = true;
    }

    /**
     * Checks whether the driver can handle a delivery.
     *
     * @param distanceKm delivery distance
     * @param orderWeightKg order weight
     * @return true if the driver can handle the delivery
     */
    public abstract boolean canDeliver(
        double distanceKm, double orderWeightKg
    );

    
    public abstract double estimateDeliveryTime(
        double distanceKm
    );

    
    public void assignToDelivery() {

        if (!available) {
            throw new IllegalStateException(
                "Driver is already busy."
            );
        }

        available = false;
    }

    
    public void completeDelivery() {
        available = true;
    }

    
    public void updateLocation(
            double latitude, double longitude) {

        validateCoordinates(latitude, longitude);

        this.currentLatitude = latitude;
        this.currentLongitude = longitude;
    }

    /**
     * Validates geographical coordinates.
     */
    private void validateCoordinates(
            double latitude, double longitude) {

        if (!Double.isFinite(latitude)
                || !Double.isFinite(longitude)
                || latitude < -90 || latitude > 90
                || longitude < -180 || longitude > 180) {

            throw new IllegalArgumentException(
                "Invalid geographical coordinates."
            );
        }
    }

    public String getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public double getCurrentLatitude() {
        return currentLatitude;
    }

    public double getCurrentLongitude() {
        return currentLongitude;
    }
}
