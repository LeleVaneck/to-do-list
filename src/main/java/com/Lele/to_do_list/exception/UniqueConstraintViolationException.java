package com.Lele.to_do_list.exception;

import lombok.Getter;

/**
 * This class represents a custom runtime exception to handle unique constraint violations.
 * This exception is typically thrown when an operation violates a uniqueness constraint, such as attempting to insert a duplicate record into a database.
 */
@Getter
public class UniqueConstraintViolationException extends RuntimeException {
    private String fieldName;

    public UniqueConstraintViolationException(String message) {
        super(message);
    }

    public UniqueConstraintViolationException(String message, String fieldName) {
        super(message);
        this.fieldName = fieldName;
    }
}
