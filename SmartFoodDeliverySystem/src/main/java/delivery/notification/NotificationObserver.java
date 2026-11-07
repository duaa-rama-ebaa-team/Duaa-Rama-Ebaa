
package delivery.notification;


public interface NotificationObserver {
    void update(OrderStatusEvent event);
}
