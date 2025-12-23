package de.canberk.spring_boot_demo_service.consumer;

import de.canberk.spring_boot_demo_service.event.GreetingCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

/**
 * Kafka Consumer for greeting events
 */
@Component
public class GreetingEventConsumer {

    private static final Logger logger = LoggerFactory.getLogger(GreetingEventConsumer.class);

    /**
     * Listens to greeting events and processes them
     * 
     * @KafkaListener automatically deserializes JSON to GreetingCreatedEvent
     * Headers provide metadata about the message
     */
    @KafkaListener(topics = "${app.kafka.topics.greeting-events}")
    public void handleGreetingCreated(
        @Payload GreetingCreatedEvent event,
        @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
        @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
        @Header(KafkaHeaders.OFFSET) long offset) {

        logger.info("Received GreetingCreatedEvent: {} from topic: {}, partition: {}, offset: {}",
            event, topic, partition, offset);

        // TODO: Your task - add business logic here!
        // 
        // Ideas for processing:
        // 1. Count greetings by recipient
        // 2. Send email notifications for personalized greetings
        // 3. Update metrics/analytics
        // 4. Store in a different database
        // 5. Trigger other events

        processGreetingEvent(event);
    }

    /**
     * Business logic for processing greeting events
     * Separated for easier testing and clarity
     */
    private void processGreetingEvent(GreetingCreatedEvent event) {
        // Simple example: Log different messages based on personalization
        if (event.personalized()) {
            logger.info("📧 Sending personalized notification to: {}", event.recipientName());
        } else {
            logger.info("📊 Recording anonymous greeting interaction");
        }

        // Simulate some processing time
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.info("✅ Processed greeting event: {}", event.greetingId());
    }
}