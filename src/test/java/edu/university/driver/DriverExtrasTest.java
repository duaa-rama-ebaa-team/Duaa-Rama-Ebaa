package edu.university.driver;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DriverExtrasTest {

    @Test
    void estimatesDeliveryTimeInMinutes() {
        assertEquals(30, new BicycleDriver("B", "b", 32, 35).estimateDeliveryTime(6), 0.001);
        assertEquals(60, new MotorcycleDriver("M", "m", 32, 35).estimateDeliveryTime(35), 0.001);
        assertEquals(60, new CarDriver("C", "c", 32, 35).estimateDeliveryTime(45), 0.001);
        assertEquals(30, new ElectricVehicleDriver("E", "e", 32, 35, 80).estimateDeliveryTime(20), 0.001);
    }

    @Test
    void estimatesRejectInvalidDistance() {
        assertThrows(IllegalArgumentException.class, () -> new BicycleDriver("B", "b", 32, 35).estimateDeliveryTime(0));
        assertThrows(IllegalArgumentException.class, () -> new MotorcycleDriver("M", "m", 32, 35).estimateDeliveryTime(-1));
        assertThrows(IllegalArgumentException.class, () -> new CarDriver("C", "c", 32, 35).estimateDeliveryTime(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new ElectricVehicleDriver("E", "e", 32, 35, 80).estimateDeliveryTime(0));
    }

    @Test
    void canDeliverRejectsNonFiniteAndNonPositiveValues() {
        Driver[] drivers = {
                new BicycleDriver("B", "b", 32, 35),
                new MotorcycleDriver("M", "m", 32, 35),
                new CarDriver("C", "c", 32, 35),
                new ElectricVehicleDriver("E", "e", 32, 35, 100)
        };
        for (Driver driver : drivers) {
            assertFalse(driver.canDeliver(Double.NaN, 1));
            assertFalse(driver.canDeliver(1, Double.POSITIVE_INFINITY));
            assertFalse(driver.canDeliver(0, 1));
            assertFalse(driver.canDeliver(1, 0));
            assertTrue(driver.canDeliver(1, 1));
        }
    }

    @Test
    void busyDriversCannotDeliver() {
        Driver driver = new MotorcycleDriver("M", "m", 32, 35);
        driver.assignToDelivery();
        assertFalse(driver.canDeliver(1, 1));
    }

    @Test
    void locationCanBeUpdated() {
        Driver driver = new CarDriver("C", "c", 32, 35);
        driver.updateLocation(31.5, 34.5);

        assertEquals(31.5, driver.getCurrentLatitude(), 0.001);
        assertEquals(34.5, driver.getCurrentLongitude(), 0.001);
        assertEquals("C", driver.getDriverId());
        assertEquals("c", driver.getName());
        assertThrows(IllegalArgumentException.class, () -> driver.updateLocation(95, 0));
        assertThrows(IllegalArgumentException.class, () -> driver.updateLocation(0, Double.NaN));
    }

    @Test
    void driverConstructorValidatesIdentity() {
        assertThrows(IllegalArgumentException.class, () -> new CarDriver(null, "n", 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new CarDriver(" ", "n", 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new CarDriver("id", null, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new CarDriver("id", " ", 1, 1));
    }

    @Test
    void electricDriverValidatesBattery() {
        assertThrows(IllegalArgumentException.class, () -> new ElectricVehicleDriver("E", "e", 1, 1, -1));
        assertThrows(IllegalArgumentException.class, () -> new ElectricVehicleDriver("E", "e", 1, 1, 101));
        assertThrows(IllegalArgumentException.class, () -> new ElectricVehicleDriver("E", "e", 1, 1, Double.NaN));

        ElectricVehicleDriver driver = new ElectricVehicleDriver("E", "e", 1, 1, 50);
        assertThrows(IllegalArgumentException.class, () -> driver.rechargeBattery(0));
        assertThrows(IllegalArgumentException.class, () -> driver.rechargeBattery(Double.NaN));
        assertFalse(driver.canDeliver(50, 5)); // above the 40 km limit
        assertFalse(driver.canDeliver(5, 40)); // above the 35 kg limit
    }
}
