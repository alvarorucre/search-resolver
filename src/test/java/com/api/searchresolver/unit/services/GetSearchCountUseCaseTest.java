package com.api.searchresolver.unit.services;


import com.api.searchresolver.application.services.FingerprintGenerator;
import com.api.searchresolver.application.services.GetSearchCountUseCaseImpl;
import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchCountResult;
import com.api.searchresolver.domain.ports.out.SearchRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class GetSearchCountUseCaseTest {

    @Mock
    private SearchRepository repository;

    @Mock
    private FingerprintGenerator fingerprintGenerator;

    @InjectMocks
    private GetSearchCountUseCaseImpl useCase;

    @Test
    @DisplayName("Test executeCount returns SearchCountResult")
    void testExecuteCountReturnsSearchCountResult() {

        String searchId = "ABC123";

        Search search = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(20, 30)
        );

        String fingerprint = "HOTEL123|2023-12-29|2023-12-31|20-30";

        when(repository.findById(searchId)).thenReturn(Optional.of(search));
        when(fingerprintGenerator.generate(search)).thenReturn(fingerprint);
        when(repository.countByFingerprint(fingerprint)).thenReturn(5L);

        SearchCountResult result = useCase.executeCount(searchId);

        assertEquals(searchId, result.searchId());
        assertEquals(search, result.search());
        assertEquals(5L, result.count());
    }

    @Test
    @DisplayName("Test executeCount throws exception when search not found")
    void testExecuteCountThrowsExceptionWhenSearchNotFound() {

        String searchId = "NOPE";

        when(repository.findById(searchId)).thenReturn(Optional.empty());

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> useCase.executeCount(searchId));

        assertTrue(ex.getMessage().contains("Search not found"));
    }
}
