
package edu.university.assignment;

import edu.university.driver.Driver;


public class DriverDistanceCalculator {
    private static final double EARTH_RADIUS_KM = 6371.0;

    public double calculateDistance(Driver driver, double latitude, double longitude) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null.");
        }
        if (!Double.isFinite(latitude) || !Double.isFinite(longitude)
                || latitude < -90 || latitude > 90
                || longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Invalid pickup coordinates.");
        }

        double lat1 = Math.toRadians(driver.getCurrentLatitude());
        double lat2 = Math.toRadians(latitude);
        double deltaLat = lat2 - lat1;
        double deltaLon = Math.toRadians(longitude - driver.getCurrentLongitude());

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);
       
        a = Math.max(0.0, Math.min(1.0, a));
        double centralAngle = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1.0 - a));
        return EARTH_RADIUS_KM * centralAngle;
    }
}
