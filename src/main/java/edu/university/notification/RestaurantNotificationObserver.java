package edu.university.notification;

import edu.university.domain.Status;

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
            Status status = event.getNewStatus();
            if (status == Status.Pending || status == Status.Confirmed
                    || status == Status.Preparing || status == Status.Cancelled) {
                send("Restaurant order update " + event.getOrderId(),
                        "Order status changed to: " + status);
            }
        }
    }
}