package com.Lele.to_do_list.exception;

/**
 * This class represents a custom runtime exception to handle scenarios where an entity is not found.
 * This exception is typically thrown when a query for a specific entity returns null or empty.
 */
public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
