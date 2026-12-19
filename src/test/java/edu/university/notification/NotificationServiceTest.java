package edu.university.notification;

import edu.university.domain.OrderStatus;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NotificationServiceTest {
    @Test
    void customerIsNotifiedWhenDriverAssignedAndDelivered() {
        NotificationChannel channel = mock(NotificationChannel.class);
        CustomerNotificationObserver customer =
                new CustomerNotificationObserver("customer@example.com", channel);
        NotificationService service = new NotificationService();
        service.registerObserver("O-1", customer);

        service.publishDriverAssigned("O-1", "Sami");
        service.publishStatusChange("O-1", OrderStatus.DELIVERED);

        verify(channel, times(2)).sendNotification(
                eq("customer@example.com"), anyString(), anyString());
    }

    @Test
    void observersAreScopedToTheirOrder() {
        NotificationChannel channel = mock(NotificationChannel.class);
        CustomerNotificationObserver customer =
                new CustomerNotificationObserver("customer@example.com", channel);
        NotificationService service = new NotificationService();
        service.registerObserver("O-1", customer);

        service.publishStatusChange("O-2", OrderStatus.DELIVERED);

        verifyNoInteractions(channel);
    }

    @Test
    void removedObserverReceivesNoFurtherEvents() {
        NotificationChannel channel = mock(NotificationChannel.class);
        CustomerNotificationObserver customer =
                new CustomerNotificationObserver("customer@example.com", channel);
        NotificationService service = new NotificationService();
        service.registerObserver("O-1", customer);
        service.removeObserver("O-1", customer);

        service.publishStatusChange("O-1", OrderStatus.DELIVERED);

        verifyNoInteractions(channel);
    }
}
