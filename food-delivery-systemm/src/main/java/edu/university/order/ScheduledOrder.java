package edu.university.order;

import edu.university.domain.Order;
import edu.university.domain.OrderItem;
import edu.university.domain.Status;

import java.time.LocalDateTime;
import java.util.List;

public class ScheduledOrder extends Order {

    private LocalDateTime scheduledTime;

    public ScheduledOrder(int id, Status status, List<OrderItem> items, LocalDateTime scheduledTime) {
        super(id, status, items);

        if (scheduledTime == null || !scheduledTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Scheduled time must be in the future");
        }

        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }
}