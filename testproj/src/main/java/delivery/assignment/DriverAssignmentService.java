
package delivery.assignment;


import java.util.List;
import java.util.Optional;
import delivery.driver.Driver;
import delivery.notification.NotificationService;

/**
 * Executes driver assignment and marks the selected driver busy.
 */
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
        return assignDriver(null, drivers, request);
    }

    /**
     * Assigns a driver and optionally publishes a driver-assigned event.
     *
     * @param orderId order identifier; may be null when notifications are not used
     * @param drivers candidate drivers
     * @param request pickup, route distance, and order weight
     * @return selected driver, or Optional.empty() when no candidate is eligible
     */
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

    public void setStrategy(DriverAssignmentStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Assignment strategy cannot be null.");
        }
        this.strategy = strategy;
    }
}
