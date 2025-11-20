package com.api.searchResolver.unit.infrastructure;

import com.api.searchResolver.application.events.SearchEvent;
import com.api.searchResolver.application.mapper.SearchEventMapper;
import com.api.searchResolver.application.services.FingerprintGenerator;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.out.SearchRepository;
import com.api.searchResolver.infrastructure.in.consumer.kafka.KafkaSearchEventConsumer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaSearchEventConsumerTest {

    @Mock
    private SearchRepository repository;

    @Mock
    private SearchEventMapper mapper;

    @Mock
    private FingerprintGenerator fingerprintGenerator;

    @InjectMocks
    private KafkaSearchEventConsumer consumer;

    @Test
    @DisplayName("Test consume processes event and saves to repository")
    void testConsumeProcessesEventAndSavesToRepository() {

        SearchEvent event = new SearchEvent(
                "ID123",
                "HOTEL123",
                "29/12/2023",
                "31/12/2023",
                List.of(30, 20)
        );

        Search search = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(30, 20)
        );

        SearchId searchId = new SearchId("ID123");
        String fingerprint = "FINGERPRINT";

        when(mapper.toDomain(event)).thenReturn(search);
        when(mapper.toSearchId(event)).thenReturn(searchId);
        when(fingerprintGenerator.generate(search)).thenReturn(fingerprint);

        consumer.consume(event);

        verify(mapper).toDomain(event);
        verify(mapper).toSearchId(event);
        verify(fingerprintGenerator).generate(search);
        verify(repository).save(searchId, search, fingerprint);
    }
}
