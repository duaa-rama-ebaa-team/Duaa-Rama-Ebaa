
package com.fooddelivery.domain;

import java.util.Arrays;
import java.util.List;

public enum OrderStatus {

    PENDING,
    CONFIRMED,
    PREPARING,
    READY,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED;

    private List<OrderStatus> allowedNext;

    static {
        PENDING.allowedNext = Arrays.asList(CONFIRMED, CANCELLED);
        CONFIRMED.allowedNext = Arrays.asList(PREPARING, CANCELLED);
        PREPARING.allowedNext = Arrays.asList(READY);
        READY.allowedNext = Arrays.asList(OUT_FOR_DELIVERY);
        OUT_FOR_DELIVERY.allowedNext = Arrays.asList(DELIVERED);
        DELIVERED.allowedNext = Arrays.asList();
        CANCELLED.allowedNext = Arrays.asList();
    }

    public boolean canTransitionTo(OrderStatus next) {
        return allowedNext.contains(next);
    }
}
