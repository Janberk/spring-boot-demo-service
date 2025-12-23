package de.canberk.spring_boot_demo_service.service;

import de.canberk.spring_boot_demo_service.event.GreetingCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

/**
 * Event Publisher Service - publishes domain events to Kafka
 */
@Service
public class EventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(EventPublisher.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired
    public EventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Publishes a GreetingCreatedEvent to Kafka
     * 
     * @param event The event to publish
     * @param topicName The Kafka topic to publish to
     */
    public void publishGreetingCreated(GreetingCreatedEvent event, String topicName) {
        logger.info("Publishing GreetingCreatedEvent for greetingId: {} to topic: {}",
            event.greetingId(), topicName);

        kafkaTemplate.send(topicName, event.greetingId(), event)
            .whenComplete((result, ex) -> {
                if (ex != null) {
                    // Handle failure
                    logger.error("Failed to publish event for greetingId: {} to topic: {}. Error: {}",
                        event.greetingId(), topicName, ex.getMessage(), ex);
                } else {
                    // Handle success
                    var metadata = result.getRecordMetadata();
                    logger.info("Successfully published event for greetingId: {} to topic: {} " +
                        "at partition: {}, offset: {}",
                        event.greetingId(), metadata.topic(),
                        metadata.partition(), metadata.offset());
                }
            });
    }

    // throw new UnsupportedOperationException("TODO: Implement this method!");
}