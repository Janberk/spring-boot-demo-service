package de.canberk.spring_boot_demo_service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;

@SpringBootTest
@ComponentScan(excludeFilters = @ComponentScan.Filter(classes = {
        de.canberk.spring_boot_demo_service.service.EventPublisher.class,
        de.canberk.spring_boot_demo_service.consumer.GreetingEventConsumer.class
}))
class SpringBootDemoServiceApplicationTests {

    @Test
    void contextLoads() {
    }

}
