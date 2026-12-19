package edu.university.notification;

import edu.university.domain.OrderStatus;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NotificationObserversTest {

    private static class RecordingChannel implements NotificationChannel {
        private final List<String> recipients = new ArrayList<>();
        private final List<String> subjects = new ArrayList<>();
        private final List<String> messages = new ArrayList<>();

        @Override
        public void sendNotification(String recipient, String subject, String message) {
            recipients.add(recipient);
            subjects.add(subject);
            messages.add(message);
        }

        int count() {
            return subjects.size();
        }
    }

    @Test
    void customerGetsDriverAssignedAndDeliveryUpdatesOnly() {
        RecordingChannel channel = new RecordingChannel();
        CustomerNotificationObserver observer = new CustomerNotificationObserver("c@example.com", channel);

        observer.update(OrderStatusEvent.driverAssigned("O-1", "Sami"));
        observer.update(OrderStatusEvent.statusChanged("O-1", OrderStatus.OUT_FOR_DELIVERY));
        observer.update(OrderStatusEvent.statusChanged("O-1", OrderStatus.DELIVERED));
        observer.update(OrderStatusEvent.statusChanged("O-1", OrderStatus.PREPARING));

        assertEquals(3, channel.count());
        assertEquals("c@example.com", channel.recipients.get(0));
        assertTrue(channel.messages.get(0).contains("Sami"));
    }

    @Test
    void driverGetsReadyAndCancelledUpdatesOnly() {
        RecordingChannel channel = new RecordingChannel();
        DriverNotificationObserver observer = new DriverNotificationObserver("d@example.com", channel);

        observer.update(OrderStatusEvent.statusChanged("O-2", OrderStatus.READY_FOR_PICKUP));
        observer.update(OrderStatusEvent.statusChanged("O-2", OrderStatus.CANCELLED));
        observer.update(OrderStatusEvent.statusChanged("O-2", OrderStatus.DELIVERED));
        observer.update(OrderStatusEvent.driverAssigned("O-2", "Sami"));

        assertEquals(2, channel.count());
    }

    @Test
    void restaurantGetsKitchenRelatedUpdatesOnly() {
        RecordingChannel channel = new RecordingChannel();
        RestaurantNotificationObserver observer = new RestaurantNotificationObserver("r@example.com", channel);

        observer.update(OrderStatusEvent.statusChanged("O-3", OrderStatus.PENDING));
        observer.update(OrderStatusEvent.statusChanged("O-3", OrderStatus.CONFIRMED));
        observer.update(OrderStatusEvent.statusChanged("O-3", OrderStatus.PREPARING));
        observer.update(OrderStatusEvent.statusChanged("O-3", OrderStatus.CANCELLED));
        observer.update(OrderStatusEvent.statusChanged("O-3", OrderStatus.DELIVERED));
        observer.update(OrderStatusEvent.driverAssigned("O-3", "Sami"));

        assertEquals(4, channel.count());
    }

    @Test
    void observersRejectNullEvents() {
        RecordingChannel channel = new RecordingChannel();
        assertThrows(IllegalArgumentException.class,
                () -> new CustomerNotificationObserver("a@b.c", channel).update(null));
        assertThrows(IllegalArgumentException.class,
                () -> new DriverNotificationObserver("a@b.c", channel).update(null));
        assertThrows(IllegalArgumentException.class,
                () -> new RestaurantNotificationObserver("a@b.c", channel).update(null));
    }

    @Test
    void observersRejectInvalidRecipientOrChannel() {
        RecordingChannel channel = new RecordingChannel();
        assertThrows(IllegalArgumentException.class,
                () -> new CustomerNotificationObserver(null, channel));
        assertThrows(IllegalArgumentException.class,
                () -> new DriverNotificationObserver("  ", channel));
        assertThrows(IllegalArgumentException.class,
                () -> new RestaurantNotificationObserver("a@b.c", null));
    }

    @Test
    void consoleChannelPrintsWithoutFailing() {
        assertDoesNotThrow(() ->
                new ConsoleNotificationChannel().sendNotification("a@b.c", "Subject", "Message"));
    }

    @Test
    void statusEventStoresItsData() {
        OrderStatusEvent changed = OrderStatusEvent.statusChanged("O-4", OrderStatus.CONFIRMED);
        assertEquals("O-4", changed.getOrderId());
        assertEquals(NotificationEventType.STATUS_CHANGED, changed.getEventType());
        assertEquals(OrderStatus.CONFIRMED, changed.getNewStatus());
        assertNotNull(changed.getEventTime());

        OrderStatusEvent assigned = OrderStatusEvent.driverAssigned("O-4", "Sami");
        assertEquals(NotificationEventType.DRIVER_ASSIGNED, assigned.getEventType());
        assertEquals("Sami", assigned.getDriverName());
    }

    @Test
    void statusEventRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> OrderStatusEvent.statusChanged("O-5", null));
        assertThrows(IllegalArgumentException.class, () -> OrderStatusEvent.statusChanged(" ", OrderStatus.PENDING));
        assertThrows(IllegalArgumentException.class, () -> OrderStatusEvent.driverAssigned("O-5", " "));
        assertThrows(IllegalArgumentException.class, () -> OrderStatusEvent.driverAssigned(null, "Sami"));
    }

    @Test
    void serviceTracksObserversPerOrder() {
        RecordingChannel channel = new RecordingChannel();
        CustomerNotificationObserver observer = new CustomerNotificationObserver("c@example.com", channel);
        NotificationService service = new NotificationService();

        assertEquals(0, service.getObserverCount("O-6"));
        service.registerObserver("O-6", observer);
        service.registerObserver("O-6", observer);
        assertEquals(1, service.getObserverCount("O-6"));

        service.publishStatusChange("O-6", OrderStatus.DELIVERED);
        assertEquals(1, channel.count());

        service.removeObserver("O-6", observer);
        service.removeObserver("O-unknown", observer);
        assertEquals(0, service.getObserverCount("O-6"));
    }

    @Test
    void serviceRejectsInvalidInput() {
        NotificationService service = new NotificationService();
        RecordingChannel channel = new RecordingChannel();
        assertThrows(IllegalArgumentException.class,
                () -> service.registerObserver(null, new CustomerNotificationObserver("a@b.c", channel)));
        assertThrows(IllegalArgumentException.class, () -> service.registerObserver("O-7", null));
        assertThrows(IllegalArgumentException.class, () -> service.publishStatusChange(" ", OrderStatus.PENDING));
        assertThrows(IllegalArgumentException.class, () -> service.getObserverCount(null));
    }
}
