package edu.university.driver;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DriverTypesTest {
    @Test
    void bicycleAcceptsShortLightDelivery() {
        Driver driver = new BicycleDriver("B1", "Ali", 32.22, 35.25);
        assertTrue(driver.canDeliver(4, 4));
        assertFalse(driver.canDeliver(6, 2));
        assertFalse(driver.canDeliver(2, 6));
    }

    @Test
    void motorcycleAndCarRespectTheirLimits() {
        Driver motorcycle = new MotorcycleDriver("M1", "M", 32.22, 35.25);
        Driver car = new CarDriver("C1", "C", 32.22, 35.25);
        assertTrue(motorcycle.canDeliver(18, 12));
        assertFalse(motorcycle.canDeliver(21, 12));
        assertTrue(car.canDeliver(45, 40));
        assertFalse(car.canDeliver(51, 10));
    }

    @Test
    void electricDriverChecksBatteryAndCanRecharge() {
        ElectricVehicleDriver driver =
                new ElectricVehicleDriver("E1", "E", 32.22, 35.25, 30);
        assertFalse(driver.canDeliver(10, 10)); // needs 25%, plus 10% reserve
        driver.rechargeBattery(10);
        assertTrue(driver.canDeliver(10, 10));
        driver.rechargeBattery(100);
        assertEquals(100, driver.getBatteryPercentage(), 0.001);
    }

    @Test
    void driverAvailabilityChangesAfterAssignment() {
        Driver driver = new CarDriver("C2", "Driver", 32.22, 35.25);
        driver.assignToDelivery();
        assertFalse(driver.isAvailable());
        assertThrows(IllegalStateException.class, driver::assignToDelivery);
        driver.completeDelivery();
        assertTrue(driver.isAvailable());
    }

    @Test
    void invalidCoordinatesAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver("C3", "X", 100, 0));
    }
}
