package com.api.searchresolver.infrastructure.out.kafka;

import com.api.searchresolver.application.events.SearchEvent;
import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;
import com.api.searchresolver.domain.ports.out.SearchEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Kafka publisher that sends SearchEvent messages to a Kafka topic.
 */
@Component
public class KafkaSearchEventPublisher implements SearchEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(KafkaSearchEventPublisher.class);

    private final String topic;
    private final KafkaTemplate<String, SearchEvent> kafkaTemplate;

    public KafkaSearchEventPublisher(
            KafkaTemplate<String, SearchEvent> kafkaTemplate,
            @Value("${kafka.topic.search-events}") String topic)
    {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Override
    public void publish(SearchId id, Search search) {

        // Build event
        SearchEvent event = SearchEvent.from(id, search);

        // Log event
        logger.info("Publishing event to Kafka: {}", event);

        // Send to kafka
        kafkaTemplate.send(topic, event);
    }
}
