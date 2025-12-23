package de.canberk.spring_boot_demo_service.service;

import de.canberk.spring_boot_demo_service.domain.Greeting;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.context.annotation.Primary;

/**
 * Test version of GreetingService without Kafka dependency
 */
@TestComponent
@Primary
public class TestGreetingService extends GreetingService {

    public TestGreetingService() {
        super(null, "test-topic");
    }

    @Override
    public Greeting generateGreeting(String name) {
        // Skip event publishing in tests
        return Greeting.create(name);
    }
}