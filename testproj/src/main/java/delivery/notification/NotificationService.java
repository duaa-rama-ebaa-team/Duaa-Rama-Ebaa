
package delivery.notification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Publishes order events only to observers registered for that order.
 */
public class NotificationService {
    private final Map<String, List<NotificationObserver>> observersByOrder =
            new HashMap<String, List<NotificationObserver>>();

    public void registerObserver(String orderId, NotificationObserver observer) {
        validateOrderId(orderId);
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null.");
        }
        List<NotificationObserver> observers = observersByOrder.get(orderId);
        if (observers == null) {
            observers = new ArrayList<NotificationObserver>();
            observersByOrder.put(orderId, observers);
        }
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(String orderId, NotificationObserver observer) {
        validateOrderId(orderId);
        List<NotificationObserver> observers = observersByOrder.get(orderId);
        if (observers != null) {
            observers.remove(observer);
            if (observers.isEmpty()) {
                observersByOrder.remove(orderId);
            }
        }
    }

    public void publishStatusChange(String orderId, OrderStatus newStatus) {
        publish(orderId, OrderStatusEvent.statusChanged(orderId, newStatus));
    }

    public void publishDriverAssigned(String orderId, String driverName) {
        publish(orderId, OrderStatusEvent.driverAssigned(orderId, driverName));
    }

    private void publish(String orderId, OrderStatusEvent event) {
        validateOrderId(orderId);
        List<NotificationObserver> observers = observersByOrder.get(orderId);
        if (observers == null) {
            return;
        }
        // Copy to avoid modification problems if an observer is removed during notification.
        List<NotificationObserver> snapshot =
                new ArrayList<NotificationObserver>(observers);
        for (NotificationObserver observer : snapshot) {
            observer.update(event);
        }
    }

    public int getObserverCount(String orderId) {
        validateOrderId(orderId);
        List<NotificationObserver> observers = observersByOrder.get(orderId);
        return observers == null ? 0 : observers.size();
    }

    private void validateOrderId(String orderId) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID is required.");
        }
    }
}
