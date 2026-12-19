
package com.fooddelivery.service;

import com.fooddelivery.exception.BelowMinimumOrderException;
import com.fooddelivery.exception.InvalidAddressException;
import com.fooddelivery.exception.OutsideDeliveryZoneException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryPolicyServiceTest {

    private final DeliveryPolicyService service =
            new DeliveryPolicyService();

    @Test
    void validDelivery() {
        assertDoesNotThrow(() ->
                service.validateDelivery(true, 100, "Nablus"));
    }

    @Test
    void outsideDeliveryZone() {
        assertThrows(OutsideDeliveryZoneException.class, () ->
                service.validateDelivery(false, 100, "Nablus"));
    }

    @Test
    void belowMinimumOrder() {
        assertThrows(BelowMinimumOrderException.class, () ->
                service.validateDelivery(true, 30, "Nablus"));
    }

    @Test
    void invalidAddress() {
        assertThrows(InvalidAddressException.class, () ->
                service.validateDelivery(true, 100, ""));
    }

    @Test
    void nullAddress() {
        assertThrows(InvalidAddressException.class, () ->
                service.validateDelivery(true, 100, null));
    }
}
