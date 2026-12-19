package edu.university.assignment;

import edu.university.domain.OrderStatus;
import edu.university.driver.CarDriver;
import edu.university.driver.Driver;
import edu.university.notification.CustomerNotificationObserver;
import edu.university.notification.NotificationChannel;
import edu.university.notification.NotificationService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentExtrasTest {

    private final AssignmentRequest request = new AssignmentRequest(32.22, 35.25, 5, 2);

    @Test
    void distanceCalculatorMeasuresDistanceBetweenPoints() {
        DriverDistanceCalculator calculator = new DriverDistanceCalculator();
        Driver driver = new CarDriver("C1", "Car", 32.22, 35.25);

        assertEquals(0.0, calculator.calculateDistance(driver, 32.22, 35.25), 0.001);
        assertTrue(calculator.calculateDistance(driver, 32.32, 35.25) > 10);
    }

    @Test
    void distanceCalculatorRejectsInvalidInput() {
        DriverDistanceCalculator calculator = new DriverDistanceCalculator();
        Driver driver = new CarDriver("C1", "Car", 32.22, 35.25);

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDistance(null, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDistance(driver, 91, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateDistance(driver, 0, Double.NaN));
    }

    @Test
    void serviceNotifiesObserversWhenOrderIdIsGiven() {
        List<String> sent = new ArrayList<>();
        NotificationChannel channel = (recipient, subject, message) -> sent.add(message);
        NotificationService notifications = new NotificationService();
        notifications.registerObserver("O-9", new CustomerNotificationObserver("c@example.com", channel));

        DriverAssignmentService service =
                new DriverAssignmentService(new NearestDriverStrategy(), notifications);
        Driver driver = new CarDriver("C1", "Sami", 32.22, 35.25);

        Optional<Driver> selected = service.assignDriver("O-9", Collections.singletonList(driver), request);

        assertTrue(selected.isPresent());
        assertEquals(1, sent.size());
        assertTrue(sent.get(0).contains("Sami"));
    }

    @Test
    void serviceReturnsEmptyWhenNobodyCanDeliver() {
        DriverAssignmentService service = new DriverAssignmentService(new FastestDriverStrategy());
        assertFalse(service.assignDriver(Collections.<Driver>emptyList(), request).isPresent());
    }

    @Test
    void serviceRejectsNullInput() {
        DriverAssignmentService service = new DriverAssignmentService(new NearestDriverStrategy());
        assertThrows(IllegalArgumentException.class, () -> service.assignDriver(null, request));
        assertThrows(IllegalArgumentException.class,
                () -> service.assignDriver(Collections.<Driver>emptyList(), null));
        assertThrows(IllegalArgumentException.class, () -> service.setStrategy(null));
    }

    @Test
    void strategiesSkipNullDriversAndRejectNullInput() {
        Driver driver = new CarDriver("C1", "Car", 32.22, 35.25);
        List<Driver> drivers = Arrays.asList(null, driver);

        assertTrue(new NearestDriverStrategy().selectDriver(drivers, request).isPresent());
        assertTrue(new FastestDriverStrategy().selectDriver(drivers, request).isPresent());

        assertThrows(IllegalArgumentException.class, () -> new NearestDriverStrategy().selectDriver(null, request));
        assertThrows(IllegalArgumentException.class, () -> new FastestDriverStrategy().selectDriver(drivers, null));
        assertThrows(IllegalArgumentException.class, () -> new NearestDriverStrategy(null));
        assertThrows(IllegalArgumentException.class, () -> new FastestDriverStrategy(null));
    }

    @Test
    void requestExposesItsValuesAndValidatesThem() {
        assertEquals(32.22, request.getPickupLatitude(), 0.001);
        assertEquals(35.25, request.getPickupLongitude(), 0.001);
        assertEquals(5, request.getDeliveryDistanceKm(), 0.001);
        assertEquals(2, request.getOrderWeightKg(), 0.001);

        assertThrows(IllegalArgumentException.class, () -> new AssignmentRequest(100, 0, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new AssignmentRequest(0, 200, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new AssignmentRequest(0, 0, 1, 0));
        assertEquals(OrderStatus.PENDING, OrderStatus.valueOf("PENDING"));
    }
}
