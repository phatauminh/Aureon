package com.aureon.domain.exception;

/**
 * Thrown when the upstream gold price feed cannot be reached or returns an
 * unusable response and no cached/last-known price is available.
 */
public class PriceFeedUnavailableException extends RuntimeException {

    public PriceFeedUnavailableException(String message) {
        super(message);
    }

    public PriceFeedUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
