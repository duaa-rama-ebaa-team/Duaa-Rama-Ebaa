package edu.university.notification;

import edu.university.domain.Status;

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
            Status status = event.getNewStatus();
            if (status == Status.Ready
                    || status == Status.Cancelled) {
                send("Driver order update " + event.getOrderId(),
                        "Order status changed to: " + status);
            }
        }
    }
}