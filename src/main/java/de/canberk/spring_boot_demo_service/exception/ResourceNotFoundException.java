package de.canberk.spring_boot_demo_service.exception;

/**
 * Custom exception for when a requested resource is not found
 * Extends RuntimeException so it doesn't need to be declared in method signatures
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceType, Object id) {
        super("%s with id '%s' not found".formatted(resourceType, id));
    }
}