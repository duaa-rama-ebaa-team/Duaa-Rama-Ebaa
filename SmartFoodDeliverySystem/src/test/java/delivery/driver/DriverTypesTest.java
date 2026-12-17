package edu.university.driver;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DriverTypesTest {

    @Test
    void bicycleAcceptsShortLightDeliveryAndEstimatesTime() {
        Driver driver = new BicycleDriver("B1", "Ali", 32.22, 35.25);
        assertEquals("B1", driver.getDriverId());
        assertEquals("Ali", driver.getName());
        assertEquals(32.22, driver.getCurrentLatitude(), 0.0001);
        assertEquals(35.25, driver.getCurrentLongitude(), 0.0001);
        assertTrue(driver.isAvailable());

        assertTrue(driver.canDeliver(4, 4));
        assertFalse(driver.canDeliver(6, 2));
        assertFalse(driver.canDeliver(2, 6));
        assertFalse(driver.canDeliver(Double.NaN, 2));
        assertFalse(driver.canDeliver(2, Double.POSITIVE_INFINITY));
        assertEquals(30.0, driver.estimateDeliveryTime(6.0), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> driver.estimateDeliveryTime(0));
        assertThrows(IllegalArgumentException.class, () -> driver.estimateDeliveryTime(-3));
        assertThrows(IllegalArgumentException.class, () -> driver.estimateDeliveryTime(Double.NaN));
    }

    @Test
    void motorcycleAndCarRespectTheirLimitsAndEstimatesTime() {
        Driver motorcycle = new MotorcycleDriver("M1", "M", 32.22, 35.25);
        Driver car = new CarDriver("C1", "C", 32.22, 35.25);

        assertTrue(motorcycle.canDeliver(18, 12));
        assertFalse(motorcycle.canDeliver(21, 12));
        assertFalse(motorcycle.canDeliver(Double.NaN, 5));
        assertEquals(60.0, motorcycle.estimateDeliveryTime(35.0), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> motorcycle.estimateDeliveryTime(0));

        assertTrue(car.canDeliver(45, 40));
        assertFalse(car.canDeliver(51, 10));
        assertFalse(car.canDeliver(10, Double.NaN));
        assertEquals(60.0, car.estimateDeliveryTime(45.0), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> car.estimateDeliveryTime(-1));
    }

    @Test
    void electricDriverChecksBatteryRechargeAndTime() {
        ElectricVehicleDriver driver =
                new ElectricVehicleDriver("E1", "E", 32.22, 35.25, 30);

        assertFalse(driver.canDeliver(10, 10));
        assertFalse(driver.canDeliver(Double.NaN, 5));
        assertFalse(driver.canDeliver(5, Double.NaN));
        assertFalse(driver.canDeliver(0, 5));
        assertFalse(driver.canDeliver(5, 0));
        assertFalse(driver.canDeliver(45, 5));
        assertFalse(driver.canDeliver(5, 40));

        driver.assignToDelivery();
        assertFalse(driver.canDeliver(5, 5));
        driver.completeDelivery();

        driver.rechargeBattery(10);
        assertTrue(driver.canDeliver(10, 10));
        driver.rechargeBattery(100);
        assertEquals(100, driver.getBatteryPercentage(), 0.001);

        assertEquals(60.0, driver.estimateDeliveryTime(40.0), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> driver.estimateDeliveryTime(0));
        assertThrows(IllegalArgumentException.class, () -> driver.rechargeBattery(0));
        assertThrows(IllegalArgumentException.class, () -> driver.rechargeBattery(-5));
        assertThrows(IllegalArgumentException.class, () -> driver.rechargeBattery(Double.NaN));
    }

    @Test
    void driverAvailabilityAndLocationUpdatesWorkProperly() {
        Driver driver = new CarDriver("C2", "Driver", 32.22, 35.25);
        driver.assignToDelivery();
        assertFalse(driver.isAvailable());
        assertThrows(IllegalStateException.class, driver::assignToDelivery);
        driver.completeDelivery();
        assertTrue(driver.isAvailable());

        driver.updateLocation(32.25, 35.28);
        assertEquals(32.25, driver.getCurrentLatitude(), 0.0001);
        assertEquals(35.28, driver.getCurrentLongitude(), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> driver.updateLocation(95, 35));
        assertThrows(IllegalArgumentException.class, () -> driver.updateLocation(32, 200));
        assertThrows(IllegalArgumentException.class, () -> driver.updateLocation(Double.NaN, 35));
    }

    @Test
    void invalidConstructorArgumentsAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver(null, "X", 32.0, 35.0));
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver("  ", "X", 32.0, 35.0));
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver("C3", null, 32.0, 35.0));
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver("C3", "   ", 32.0, 35.0));
        assertThrows(IllegalArgumentException.class,
                () -> new CarDriver("C3", "X", 100, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new ElectricVehicleDriver("E2", "X", 32, 35, -1));
        assertThrows(IllegalArgumentException.class,
                () -> new ElectricVehicleDriver("E3", "X", 32, 35, 101));
        assertThrows(IllegalArgumentException.class,
                () -> new ElectricVehicleDriver("E4", "X", 32, 35, Double.NaN));
    }
}
