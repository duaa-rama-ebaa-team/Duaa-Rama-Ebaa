package com.fooddelivery.exception;

public class BelowMinimumOrderException extends RuntimeException {

    public BelowMinimumOrderException(String message) {
        super(message);
    }
}