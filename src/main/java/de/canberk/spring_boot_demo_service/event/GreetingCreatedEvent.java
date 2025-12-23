package de.canberk.spring_boot_demo_service.event;

import java.time.Instant;

/**
 * Domain event representing a greeting creation
 * Events capture "what happened" in your system
 * 
 * Best practices:
 * - Immutable (record)
 * - Past tense name (GreetingCreated, not CreateGreeting)
 * - Contains all relevant data
 * - Includes timestamp for event ordering
 */
public record GreetingCreatedEvent(
    String greetingId,
    String message,
    String recipientName,
    boolean personalized,
    Instant createdAt) {

    /**
     * Factory method to create event from domain model
     */
    public static GreetingCreatedEvent from(String greetingId, String message, String recipientName,
        boolean personalized) {
        return new GreetingCreatedEvent(
            greetingId,
            message,
            recipientName,
            personalized,
            Instant.now());
    }
}