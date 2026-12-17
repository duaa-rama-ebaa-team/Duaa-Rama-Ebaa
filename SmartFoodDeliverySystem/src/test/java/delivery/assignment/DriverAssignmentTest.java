package edu.university.assignment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import edu.university.domain.Order;
import edu.university.domain.Status;
import edu.university.driver.CarDriver;
import edu.university.driver.Driver;
import edu.university.driver.MotorcycleDriver;
import edu.university.notification.NotificationService;

class DriverAssignmentTest {

    @Test
    void nearestStrategySelectsClosestEligibleDriverAndHandlesEdgeCases() {
        Driver near = new CarDriver("C1", "Near", 32.2200, 35.2500);
        Driver far = new CarDriver("C2", "Far", 32.2400, 35.2700);
        Driver slowNear = new CarDriver("C3", "SlowNear", 32.2205, 35.2505);
        List<Driver> drivers = Arrays.asList(null, far, near, slowNear);
        AssignmentRequest request = new AssignmentRequest(32.2210, 35.2510, 5, 2);

        assertEquals(32.2210, request.getPickupLatitude(), 0.0001);
        assertEquals(35.2510, request.getPickupLongitude(), 0.0001);
        assertEquals(5.0, request.getDeliveryDistanceKm(), 0.0001);
        assertEquals(2.0, request.getOrderWeightKg(), 0.0001);

        Optional<Driver> selected = new NearestDriverStrategy()
                .selectDriver(drivers, request);
        assertTrue(selected.isPresent());
        assertEquals("C3", selected.get().getDriverId());

        assertThrows(IllegalArgumentException.class,
                () -> new NearestDriverStrategy(null));
        assertThrows(IllegalArgumentException.class,
                () -> new NearestDriverStrategy().selectDriver(null, request));
        assertThrows(IllegalArgumentException.class,
                () -> new NearestDriverStrategy().selectDriver(drivers, null));
    }

    @Test
    void fastestStrategySelectsFastestEligibleDriverAndHandlesEdgeCases() {
        Driver motorcycle = new MotorcycleDriver("M1", "Bike", 32.2200, 35.2500);
        Driver car = new CarDriver("C1", "Car", 32.2200, 35.2500);
        Driver farCar = new CarDriver("C2", "FarCar", 32.2600, 35.2900);
        AssignmentRequest request = new AssignmentRequest(32.2200, 35.2500, 10, 2);

        Optional<Driver> selected = new FastestDriverStrategy()
                .selectDriver(Arrays.asList(null, farCar, motorcycle, car), request);
        assertTrue(selected.isPresent());
        assertEquals("C1", selected.get().getDriverId());

        AssignmentRequest tooHeavyRequest = new AssignmentRequest(32.2200, 35.2500, 10, 100);
        assertFalse(new FastestDriverStrategy()
                .selectDriver(Collections.singletonList(car), tooHeavyRequest).isPresent());

        assertThrows(IllegalArgumentException.class,
                () -> new FastestDriverStrategy(null));
        assertThrows(IllegalArgumentException.class,
                () -> new FastestDriverStrategy().selectDriver(null, request));
        assertThrows(IllegalArgumentException.class,
                () -> new FastestDriverStrategy().selectDriver(Collections.singletonList(car), null));
    }

    @Test
    void distanceCalculatorComputesDistanceAndValidatesInputs() {
        Driver driver = new CarDriver("C1", "Ali", 32.2200, 35.2500);
        DriverDistanceCalculator calculator = new DriverDistanceCalculator();

        assertEquals(0.0, calculator.calculateDistance(driver, 32.2200, 35.2500), 0.0001);
        assertTrue(calculator.calculateDistance(driver, 32.2300, 35.2600) > 0.0);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDistance(null, 32.22, 35.25));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDistance(driver, 95.0, 35.25));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDistance(driver, 32.22, 200.0));
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateDistance(driver, Double.NaN, 35.25));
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
    void serviceMarksSelectedDriverBusyAndNotifiesWhenConfigured() {
        Driver driver = new CarDriver("C1", "Ready", 32.22, 35.25);
        AssignmentRequest request = new AssignmentRequest(32.22, 35.25, 5, 2);
        NotificationService notificationService = mock(NotificationService.class);
        DriverAssignmentService service =
                new DriverAssignmentService(new NearestDriverStrategy(), notificationService);

        Optional<Driver> selected = service.assignDriver(
                "ORD-10", Collections.singletonList(driver), request);
        assertTrue(selected.isPresent());
        assertFalse(driver.isAvailable());
        verify(notificationService).publishDriverAssigned("ORD-10", "Ready");

        Driver busyDriver = new CarDriver("C2", "Busy", 32.22, 35.25);
        busyDriver.assignToDelivery();
        assertFalse(service.assignDriver(
                "ORD-11", Collections.singletonList(busyDriver), request).isPresent());

        assertThrows(IllegalArgumentException.class,
                () -> service.assignDriver("ORD-12", null, request));
        assertThrows(IllegalArgumentException.class,
                () -> service.assignDriver("ORD-12", Collections.singletonList(driver), null));
    }

    @Test
    void serviceAssignsSelectedDriverToOrderAndValidatesOrder() {
        Driver driver = new CarDriver("C1", "Ali", 32.22, 35.25);
        Order order = new Order(101, Status.Pending, Collections.emptyList());
        AssignmentRequest request = new AssignmentRequest(32.22, 35.25, 5, 2);
        DriverAssignmentService service =
                new DriverAssignmentService(new NearestDriverStrategy());

        Optional<Driver> selected = service.assignDriver(
                order, Collections.singletonList(driver), request);
        assertTrue(selected.isPresent());
        assertEquals("Ali", order.getAssignedDriver());

        assertThrows(IllegalArgumentException.class,
                () -> service.assignDriver((Order) null, Collections.singletonList(driver), request));
    }

    @Test
    void rejectsInvalidRequestAndNullStrategy() {
        assertThrows(IllegalArgumentException.class,
                () -> new AssignmentRequest(0, 0, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new AssignmentRequest(95, 0, 5, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new AssignmentRequest(Double.NaN, 0, 5, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new DriverAssignmentService(null));
        DriverAssignmentService service = new DriverAssignmentService(new NearestDriverStrategy());
        assertThrows(IllegalArgumentException.class, () -> service.setStrategy(null));
    }
}
