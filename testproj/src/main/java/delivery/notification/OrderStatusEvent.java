
package delivery.notification;

import java.time.LocalDateTime;

/**
 * Immutable event describing a status change or driver assignment.
 */
public final class OrderStatusEvent {
    private final String orderId;
    private final NotificationEventType eventType;
    private final OrderStatus newStatus;
    private final String driverName;
    private final LocalDateTime eventTime;

    private OrderStatusEvent(String orderId, NotificationEventType eventType,
                             OrderStatus newStatus, String driverName) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID is required.");
        }
        this.orderId = orderId;
        this.eventType = eventType;
        this.newStatus = newStatus;
        this.driverName = driverName;
        this.eventTime = LocalDateTime.now();
    }

    public static OrderStatusEvent statusChanged(String orderId, OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Order status is required.");
        }
        return new OrderStatusEvent(orderId, NotificationEventType.STATUS_CHANGED,
                status, null);
    }

    public static OrderStatusEvent driverAssigned(String orderId, String driverName) {
        if (driverName == null || driverName.trim().isEmpty()) {
            throw new IllegalArgumentException("Driver name is required.");
        }
        return new OrderStatusEvent(orderId, NotificationEventType.DRIVER_ASSIGNED,
                null, driverName);
    }

    public String getOrderId() { return orderId; }
    public NotificationEventType getEventType() { return eventType; }
    public OrderStatus getNewStatus() { return newStatus; }
    public String getDriverName() { return driverName; }
    public LocalDateTime getEventTime() { return eventTime; }
}
