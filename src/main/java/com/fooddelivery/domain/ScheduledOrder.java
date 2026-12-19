package com.fooddelivery.domain;

import java.time.LocalDateTime;

public class ScheduledOrder extends Order {
    private LocalDateTime scheduledTime;

    public ScheduledOrder(int id, OrderStatus status, double total, LocalDateTime scheduledTime) {
        super(id, status, total);

        if (scheduledTime == null || !scheduledTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Scheduled time must be in the future");
        }

        this.scheduledTime = scheduledTime;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }
}