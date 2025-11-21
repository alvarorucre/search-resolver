package com.api.searchResolver.infrastructure.in.consumer.kafka;

import com.api.searchResolver.application.events.SearchEvent;
import com.api.searchResolver.application.mapper.SearchEventMapper;
import com.api.searchResolver.application.mapper.SearchMapper;
import com.api.searchResolver.application.mapper.SearchPersistenceMapper;
import com.api.searchResolver.application.services.FingerprintGenerator;
import com.api.searchResolver.domain.ports.out.SearchRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer that listens for SearchEvent messages and processes them.
 */
@Component
public class KafkaSearchEventConsumer {
    private final SearchRepository searchRepository;
    private final SearchEventMapper mapper;
    private final FingerprintGenerator fingerprintGenerator;

    public KafkaSearchEventConsumer(SearchRepository searchRepository,
                                    SearchEventMapper mapper,
                                    FingerprintGenerator fingerprintGenerator) {
        this.searchRepository = searchRepository;
        this.mapper = mapper;
        this.fingerprintGenerator = fingerprintGenerator;
    }

    @KafkaListener(
            topics = "${kafka.topic.search-events}",
            groupId = "${kafka.consumer.group-id}"
    )
    public void consume(SearchEvent event) {
        System.out.println("### EVENT RECEIVED: {}");

        // Convert event
        var search = mapper.toDomain(event);
        // Convert ID
        var searchId = mapper.toSearchId(event);
        // Generate fingerprint
        var fingerprint = fingerprintGenerator.generate(search);
        // Save to repository
        searchRepository.save(searchId, search, fingerprint);
    }
}
