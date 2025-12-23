package de.canberk.spring_boot_demo_service.dto;

/**
 * DTO (Data Transfer Object) for greeting responses
 * DTOs define the API contract - what clients see in JSON
 * Separated from domain models to allow independent evolution
 */
public record GreetingResponse(
    String message,
    long timestamp,
    boolean personalized) {
}
