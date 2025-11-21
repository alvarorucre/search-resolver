package com.api.searchResolver.infrastructure.out.kafka;

import com.api.searchResolver.application.events.SearchEvent;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.out.SearchEventPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Kafka publisher that sends SearchEvent messages to a Kafka topic.
 */
@Component
public class KafkaSearchEventPublisher implements SearchEventPublisher {

    private String topic;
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

        // Send to kafka
        kafkaTemplate.send(topic, event);
    }
}
