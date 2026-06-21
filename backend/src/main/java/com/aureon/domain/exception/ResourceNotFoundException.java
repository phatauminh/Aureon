package com.aureon.domain.exception;

/**
 * Thrown when a requested domain resource does not exist or is not visible
 * to the requesting user.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
