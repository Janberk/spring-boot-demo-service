package de.canberk.spring_boot_demo_service.service;

import de.canberk.spring_boot_demo_service.domain.Greeting;
import de.canberk.spring_boot_demo_service.event.GreetingCreatedEvent;
import de.canberk.spring_boot_demo_service.exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service layer - returns domain models, not DTOs
 * This keeps the service independent of HTTP/REST concerns
 * Now also publishes events for event-driven architecture
 */
@Service
public class GreetingService {

    private final EventPublisher eventPublisher;
    private final String greetingEventsTopic;

    public GreetingService(
        EventPublisher eventPublisher,
        @Value("${app.kafka.topics.greeting-events}") String greetingEventsTopic) {
        this.eventPublisher = eventPublisher;
        this.greetingEventsTopic = greetingEventsTopic;
    }

    /**
     * Generate a single greeting
     * Now with event publishing!
     */
    public Greeting generateGreeting(String name) {
        var greeting = Greeting.create(name);

        // Publish event - fire-and-forget pattern
        var event = GreetingCreatedEvent.from(
            UUID.randomUUID().toString(),
            greeting.message(),
            greeting.recipientName(),
            greeting.isPersonalized());

        eventPublisher.publishGreetingCreated(event, greetingEventsTopic);

        return greeting;
    }

    /**
     * Generate multiple greetings
     * Returns domain models - controller will map to DTOs
     */
    public List<Greeting> generateMultipleGreetings(List<String> names) {
        return names.stream()
            .filter(n -> Optional.ofNullable(n)
                .map(s -> !s.isBlank())
                .orElse(false))
            .map(Greeting::create)
            .toList();
    }

    /**
     * Generate custom greetings with template
     */
    public List<Greeting> generateCustomGreetings(List<String> names, String messageTemplate) {
        return names.stream()
            .filter(n -> Optional.ofNullable(n)
                .map(s -> !s.isBlank())
                .orElse(false))
            .map(name -> {
                var displayName = name.isBlank() ? "World" : name;
                return new Greeting(
                    messageTemplate.formatted(displayName),
                    displayName);
            })
            .toList();
    }

    public Greeting getGreetingById(Long id) {
        if (id > 100) {
            throw new ResourceNotFoundException("Greeting", id);
        }
        return Greeting.create("Test greeting for ID " + id);
    }

    /**
     * Test method for IllegalArgumentException handling
     */
    public Greeting generateGreetingWithValidation(String name) {
        if (name != null && name.length() > 50) {
            throw new IllegalArgumentException("Name too long: maximum 50 characters allowed");
        }
        return generateGreeting(name);
    }
}
