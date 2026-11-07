
package delivery.notification;


public class DriverNotificationObserver extends AbstractOrderObserver {
    public DriverNotificationObserver(String recipient, NotificationChannel channel) {
        super(recipient, channel);
    }

    @Override
    public void update(OrderStatusEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (event.getEventType() == NotificationEventType.STATUS_CHANGED) {
            OrderStatus status = event.getNewStatus();
            if (status == OrderStatus.READY_FOR_PICKUP
                    || status == OrderStatus.CANCELLED) {
                send("Driver order update " + event.getOrderId(),
                        "Order status changed to: " + status);
            }
        }
    }
}
