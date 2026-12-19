package edu.university.service;

import edu.university.domain.Order;
import edu.university.domain.OrderItem;
import edu.university.domain.Restaurant;
import edu.university.exception.BelowMinimumOrderException;
import edu.university.exception.InvalidAddressException;
import edu.university.exception.OutsideDeliveryZoneException;

public class DeliveryPolicyService {

    private final double minimumOrder = 50;

    public void validateDelivery(boolean inDeliveryZone,
                                 double orderTotal,
                                 String address) {

        if (!inDeliveryZone) {
            throw new OutsideDeliveryZoneException("Outside delivery zone");
        }

        if (orderTotal < minimumOrder) {
            throw new BelowMinimumOrderException("Order is below minimum");
        }

        if (address == null || address.trim().isEmpty()) {
            throw new InvalidAddressException("Invalid address");
        }
    }

    public void validateDelivery(Order order) {

        if (order == null || order.getRestaurant() == null) {
            throw new IllegalArgumentException("Order and restaurant are required");
        }

        Restaurant restaurant = order.getRestaurant();

        if (order.getDeliveryDistanceKm() > restaurant.getDeliveryZoneKm()) {
            throw new OutsideDeliveryZoneException("Outside delivery zone");
        }

        double total = 0;
        for (OrderItem item : order.getOrdercust()) {
            total += item.getTotal();
        }

        if (total < restaurant.getMinOrderValue()) {
            throw new BelowMinimumOrderException("Order is below minimum");
        }

        String address = order.getDeliveryAddress();
        if (address == null || address.trim().isEmpty()) {
            throw new InvalidAddressException("Invalid address");
        }
    }
}