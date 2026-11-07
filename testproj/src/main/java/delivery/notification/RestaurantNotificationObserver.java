
package delivery.notification;

/**
 * Notifies a restaurant about order lifecycle changes relevant to preparation.
 */
public class RestaurantNotificationObserver extends AbstractOrderObserver {
    public RestaurantNotificationObserver(String recipient, NotificationChannel channel) {
        super(recipient, channel);
    }

    @Override
    public void update(OrderStatusEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (event.getEventType() == NotificationEventType.STATUS_CHANGED) {
            OrderStatus status = event.getNewStatus();
            if (status == OrderStatus.PENDING || status == OrderStatus.CONFIRMED
                    || status == OrderStatus.PREPARING || status == OrderStatus.CANCELLED) {
                send("Restaurant order update " + event.getOrderId(),
                        "Order status changed to: " + status);
            }
        }
    }
}
