package edu.university.exception;

/**
 * Exception thrown when an order is below the minimum order value.
 * <p>
 * This exception is thrown when a customer tries to place an order
 * with a total value less than the minimum order value
 * required by the restaurant.
 * </p>
 *
 * @author Rama shtayeh
 * @version 1.0
 */
public class BelowMinimumOrderException extends RuntimeException {

    /**
     * Creates a new exception with the given message.
     *
     * @param message the detail message explaining why the exception was thrown
     */
    public BelowMinimumOrderException(String message) {
        super(message);
    }
}
