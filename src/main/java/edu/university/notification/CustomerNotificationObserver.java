package edu.university.notification;

import edu.university.domain.Status;

public class CustomerNotificationObserver extends AbstractOrderObserver {

    public CustomerNotificationObserver(String recipient, NotificationChannel channel) {
        super(recipient, channel);
    }

    @Override
    public void update(OrderStatusEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (event.getEventType() == NotificationEventType.DRIVER_ASSIGNED) {
            send("Driver assigned to order " + event.getOrderId(),
                    "A driver has been assigned to your order: " + event.getDriverName());
            return;
        }
        Status status = event.getNewStatus();
        if (status == Status.OutforDelivery
                || status == Status.Delivered) {
            send("Order " + event.getOrderId() + " update",
                    "Your order status is now: " + status);
        }
    }
}