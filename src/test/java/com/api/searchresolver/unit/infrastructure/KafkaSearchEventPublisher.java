package com.api.searchresolver.unit.infrastructure;

import com.api.searchresolver.application.events.SearchEvent;
import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;
import com.api.searchresolver.infrastructure.out.kafka.KafkaSearchEventPublisher;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class KafkaSearchEventPublisherTest {

    private static final String TOPIC = "hotel_availability_searches";

    @Mock
    private KafkaTemplate<String, SearchEvent> kafkaTemplate;

    @Test
    @DisplayName("testPublish_SendsEventToKafka")
    void testPublish_SendsEventToKafka() {

        KafkaSearchEventPublisher publisher = new KafkaSearchEventPublisher(kafkaTemplate, TOPIC);

        SearchId id = new SearchId("ABC123");

        Search search = new Search(
                "HOTELXYZ",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(20, 30)
        );

        ArgumentCaptor<SearchEvent> eventCaptor = ArgumentCaptor.forClass(SearchEvent.class);

        publisher.publish(id, search);

        verify(kafkaTemplate).send(eq(TOPIC), eventCaptor.capture());

        SearchEvent sentEvent = eventCaptor.getValue();

        assertAll(
                () -> assertEquals("ABC123", sentEvent.searchId()),
                () -> assertEquals("HOTELXYZ", sentEvent.hotelId()),
                () -> assertEquals("2023-12-29", sentEvent.checkIn()),
                () -> assertEquals("2023-12-31", sentEvent.checkOut()),
                () -> assertEquals(List.of(20, 30), sentEvent.ages())
        );
    }
}
