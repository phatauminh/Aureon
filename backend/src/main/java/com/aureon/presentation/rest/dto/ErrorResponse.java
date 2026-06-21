package com.aureon.presentation.rest.dto;

/**
 * Standard API error payload (per contracts/*.yaml ErrorResponse schema).
 */
public record ErrorResponse(String code, String message) {
}
