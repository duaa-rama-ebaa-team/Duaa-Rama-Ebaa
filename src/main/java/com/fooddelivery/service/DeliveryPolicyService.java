
package com.fooddelivery.service;

import com.fooddelivery.exception.BelowMinimumOrderException;
import com.fooddelivery.exception.InvalidAddressException;
import com.fooddelivery.exception.OutsideDeliveryZoneException;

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
}
