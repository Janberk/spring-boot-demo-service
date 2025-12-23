package de.canberk.spring_boot_demo_service.dto;

import java.time.Instant;
import java.util.List;

/**
 * Standardized error response DTO
 * Provides consistent error structure across the API
 * 
 * Benefits:
 * - Clients always get same error format
 * - Easy to parse and handle
 * - Includes all necessary debugging info
 */
public record ErrorResponse(
    Instant timestamp,
    int status,
    String error,
    String message,
    String path,
    List<ValidationError> validationErrors) {

    /**
     * Constructor for simple errors (no validation details)
     */
    public ErrorResponse(int status, String error, String message, String path) {
        this(Instant.now(), status, error, message, path, null);
    }

    /**
     * Constructor for validation errors
     */
    public ErrorResponse(int status, String error, String message, String path,
        List<ValidationError> validationErrors) {
        this(Instant.now(), status, error, message, path, validationErrors);
    }

    /**
     * Nested record for field-level validation errors
     */
    public record ValidationError(
        String field,
        String rejectedValue,
        String message) {
    }
}
