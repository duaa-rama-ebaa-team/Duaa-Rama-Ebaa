
package edu.university.assignment;

import java.util.List;
import java.util.Optional;
import edu.university.domain.Order;
import edu.university.driver.Driver;
import edu.university.notification.NotificationService;

public class DriverAssignmentService {
    private DriverAssignmentStrategy strategy;
    private final NotificationService notificationService;

    public DriverAssignmentService(DriverAssignmentStrategy strategy) {
        this(strategy, null);
    }

    public DriverAssignmentService(DriverAssignmentStrategy strategy,
                                   NotificationService notificationService) {
        setStrategy(strategy);
        this.notificationService = notificationService;
    }

    public Optional<Driver> assignDriver(List<Driver> drivers,
                                         AssignmentRequest request) {
        return assignDriver((String) null, drivers, request);
    }

    public Optional<Driver> assignDriver(String orderId, List<Driver> drivers,
                                         AssignmentRequest request) {
        if (drivers == null || request == null) {
            throw new IllegalArgumentException("Drivers and request are required.");
        }

        Optional<Driver> selected = strategy.selectDriver(drivers, request);
        if (!selected.isPresent()) {
            return Optional.empty();
        }

        Driver driver = selected.get();
        driver.assignToDelivery();

        if (notificationService != null && orderId != null && !orderId.trim().isEmpty()) {
            notificationService.publishDriverAssigned(orderId, driver.getName());
        }
        return selected;
    }

    public Optional<Driver> assignDriver(Order order, List<Driver> drivers,
                                         AssignmentRequest request) {
        if (order == null) {
            throw new IllegalArgumentException("Order is required.");
        }

        Optional<Driver> selected = assignDriver(
                String.valueOf(order.getIdOrder()), drivers, request);
        selected.ifPresent(driver -> order.setAssignedDriver(driver.getName()));
        return selected;
    }

    public void setStrategy(DriverAssignmentStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Assignment strategy cannot be null.");
        }
        this.strategy = strategy;
    }
}
