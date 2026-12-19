package edu.university.assignment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import edu.university.driver.CarDriver;
import edu.university.driver.Driver;
import edu.university.driver.MotorcycleDriver;

class DriverAssignmentTest {
    @Test
    void nearestStrategySelectsClosestEligibleDriver() {
        Driver near = new CarDriver("C1", "Near", 32.2200, 35.2500);
        Driver far = new CarDriver("C2", "Far", 32.2400, 35.2700);
        List<Driver> drivers = Arrays.asList(far, near);
        AssignmentRequest request = new AssignmentRequest(32.2210, 35.2510, 5, 2);

        Optional<Driver> selected = new NearestDriverStrategy()
                .selectDriver(drivers, request);
        assertTrue(selected.isPresent());
        assertEquals("C1", selected.get().getDriverId());
    }

    @Test
    void fastestStrategySelectsFastestEligibleDriver() {
        Driver motorcycle = new MotorcycleDriver("M1", "Bike", 32.2200, 35.2500);
        Driver car = new CarDriver("C1", "Car", 32.2200, 35.2500);
        AssignmentRequest request = new AssignmentRequest(32.2200, 35.2500, 10, 2);

        Optional<Driver> selected = new FastestDriverStrategy()
                .selectDriver(Arrays.asList(motorcycle, car), request);
        assertTrue(selected.isPresent());
        assertEquals("C1", selected.get().getDriverId());
    }

    @Test
    void unavailableDriversAreNotSelected() {
        Driver driver = new CarDriver("C1", "Busy", 32.22, 35.25);
        driver.assignToDelivery();
        AssignmentRequest request = new AssignmentRequest(32.22, 35.25, 5, 2);
        assertFalse(new NearestDriverStrategy()
                .selectDriver(Collections.singletonList(driver), request).isPresent());
    }

    @Test
    void serviceMarksSelectedDriverBusy() {
        Driver driver = new CarDriver("C1", "Ready", 32.22, 35.25);
        AssignmentRequest request = new AssignmentRequest(32.22, 35.25, 5, 2);
        DriverAssignmentService service =
                new DriverAssignmentService(new NearestDriverStrategy());

        Optional<Driver> selected = service.assignDriver(
                Collections.singletonList(driver), request);
        assertTrue(selected.isPresent());
        assertFalse(driver.isAvailable());
    }

    @Test
    void rejectsInvalidRequestAndNullStrategy() {
        assertThrows(IllegalArgumentException.class,
                () -> new AssignmentRequest(0, 0, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new DriverAssignmentService(null));
    }
}
