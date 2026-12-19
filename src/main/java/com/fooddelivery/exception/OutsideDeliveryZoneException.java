package com.fooddelivery.exception;

public class OutsideDeliveryZoneException extends RuntimeException {

    public OutsideDeliveryZoneException(String message) {
        super(message);
    }
}