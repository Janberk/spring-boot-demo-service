package de.canberk.spring_boot_demo_service.domain;

/**
 * Domain model representing a greeting
 * Domain models contain business logic and business data only
 * They are independent of HTTP/REST concerns
 */
public record Greeting(
    String message,
    String recipientName) {

    /**
     * Factory method - encapsulates creation logic
     */
    public static Greeting create(String name) {
        var displayName = (name == null || name.isBlank()) ? "World" : name;
        return new Greeting(
            "Hello, %s!".formatted(displayName),
            displayName);
    }

    /**
     * Business logic: Check if greeting is personalized
     */
    public boolean isPersonalized() {
        return !recipientName.equals("World");
    }
}
