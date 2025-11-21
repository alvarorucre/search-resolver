package com.api.searchresolver.infrastructure.in.consumer.kafka;

import com.api.searchresolver.application.events.SearchEvent;
import com.api.searchresolver.application.mapper.SearchEventMapper;
import com.api.searchresolver.application.services.FingerprintGenerator;
import com.api.searchresolver.domain.ports.out.SearchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer that listens for SearchEvent messages and processes them.
 */
@Component
public class KafkaSearchEventConsumer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaSearchEventConsumer.class);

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
        logger.info("### EVENT RECEIVED: {}", event);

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
