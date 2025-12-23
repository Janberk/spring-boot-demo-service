package de.canberk.spring_boot_demo_service.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Request DTO with validation annotations
 * 
 * Validation annotations:
 * - @NotNull: Field must not be null
 * - @NotEmpty: Collection must not be empty
 * - @Size: Limits collection/string size
 */
public record MultipleGreetingRequest(
    @NotNull(message = "Names list cannot be null") @NotEmpty(message = "Names list cannot be empty") @Size(max = 100, message = "Cannot process more than 100 names at once") List<String> names) {
}
