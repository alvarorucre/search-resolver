package com.api.searchResolver.unit.services;


import com.api.searchResolver.application.services.CreateSearchUseCaseImpl;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.out.SearchEventPublisher;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CreateSearchUseCaseTest {

    @Mock
    private SearchEventPublisher publisher;

    @InjectMocks
    private CreateSearchUseCaseImpl useCase;

    @Test
    @DisplayName("Test execute publishes event and returns search ID")
    void testExecute_PublishesEventAndReturnsSearchId() {

        Search search = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(30, 25)
        );

        SearchId result = useCase.execute(search);

        assertAll(
                () -> assertNotNull(result),
                () -> assertNotNull(result.value()),
                () -> assertFalse(result.value().isEmpty())
        );

        verify(publisher).publish(result, search);
    }
}
