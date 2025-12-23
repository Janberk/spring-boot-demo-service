package de.canberk.spring_boot_demo_service.mapper;

import de.canberk.spring_boot_demo_service.domain.Greeting;
import de.canberk.spring_boot_demo_service.dto.GreetingResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper component - converts between Domain models and DTOs
 * 
 * Benefits:
 * - Keeps controller and service clean
 * - Single responsibility for conversions
 * - Easy to test
 * - Can add complex mapping logic without cluttering other layers
 * 
 * Pattern: This follows the Mapper pattern from Domain-Driven Design
 */
@Component
public class GreetingMapper {

    public GreetingResponse toResponse(Greeting greeting) {
        return new GreetingResponse(
            greeting.message(),
            System.currentTimeMillis(),
            greeting.isPersonalized());
    }

    public GreetingResponse toResponse(Greeting greeting, long timestamp) {
        return new GreetingResponse(
            greeting.message(),
            timestamp,
            greeting.isPersonalized());
    }
}
