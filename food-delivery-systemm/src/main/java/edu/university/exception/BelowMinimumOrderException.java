package edu.university.exception;

public class BelowMinimumOrderException extends RuntimeException {

    public BelowMinimumOrderException(String message) {
        super(message);
    }
}