package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.Status;
import edu.university.exception.InvalidStatusTransitionException;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class OrderStatusService {

    private final Map<Status, List<Status>> allowedNext = new EnumMap<>(Status.class);

    public OrderStatusService() {
        allowedNext.put(Status.Pending, Arrays.asList(Status.Confirmed, Status.Cancelled));
        allowedNext.put(Status.Confirmed, Arrays.asList(Status.Preparing, Status.Cancelled));
        allowedNext.put(Status.Preparing, Arrays.asList(Status.Ready));
        allowedNext.put(Status.Ready, Arrays.asList(Status.OutforDelivery));
        allowedNext.put(Status.OutforDelivery, Arrays.asList(Status.Delivered));
        allowedNext.put(Status.Delivered, Collections.<Status>emptyList());
        allowedNext.put(Status.Cancelled, Collections.<Status>emptyList());
    }

    public boolean canTransition(Status from, Status to) {
        List<Status> next = allowedNext.get(from);
        return next != null && next.contains(to);
    }

    public void updateStatus(Order order, Status newStatus) {

        if (order == null || newStatus == null) {
            throw new IllegalArgumentException("Order and status are required");
        }

        if (order.getStu() == Status.Delivered) {
            throw new InvalidStatusTransitionException("Delivered orders cannot be modified");
        }

        if (!canTransition(order.getStu(), newStatus)) {
            throw new InvalidStatusTransitionException(
                    "Cannot change status from " + order.getStu() + " to " + newStatus);
        }

        order.setStatus(newStatus);
    }
}