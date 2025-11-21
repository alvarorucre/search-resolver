package com.api.searchresolver.unit.infrastructure;


import com.api.searchresolver.application.mapper.SearchPersistenceMapper;
import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;
import com.api.searchresolver.infrastructure.out.persistence.repository.SearchRepositoryImpl;
import com.api.searchresolver.infrastructure.out.persistence.repository.mongodb.MongoSearchRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.api.searchresolver.infrastructure.out.persistence.entity.SearchEntity;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SearchRepositoryTest {
    @Mock
    private MongoSearchRepository mongoRepository;

    @Mock
    private SearchPersistenceMapper mapper;

    @InjectMocks
    private SearchRepositoryImpl repository;

    @Test
    @DisplayName("Test save saves entity to MongoDB")
    void testSavesEntityToMongo() {

        SearchId id = new SearchId("ID123");

        Search search = new Search(
                "HOTEL1",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(10, 20)
        );

        String fingerprint = "FP123";

        SearchEntity entity = new SearchEntity(
                "ID123",
                "HOTEL1",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(10, 20),
                fingerprint
        );

        when(mapper.toEntity(id, search, fingerprint)).thenReturn(entity);

        repository.save(id, search, fingerprint);

        verify(mapper).toEntity(id, search, fingerprint);
        verify(mongoRepository).save(entity);
    }

    @Test
    @DisplayName("Test findById returns domain object when found")
    void testFindByIdReturnsDomainObject() {

        String id = "ID123";

        SearchEntity entity = new SearchEntity(
                "ID123",
                "HOTEL1",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(10, 20),
                "FP"
        );

        Search domain = new Search(
                "HOTEL1",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(10, 20)
        );

        when(mongoRepository.findById(id)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        Optional<Search> result = repository.findById(id);

        assertTrue(result.isPresent());
        assertEquals(domain, result.get());

        verify(mongoRepository).findById(id);
        verify(mapper).toDomain(entity);
    }

    @Test
    @DisplayName("Test findById returns empty when not found")
    void testFindByIdReturnsEmptyWhenNotFound() {

        when(mongoRepository.findById("NOT_FOUND")).thenReturn(Optional.empty());

        Optional<Search> result = repository.findById("NOT_FOUND");

        assertTrue(result.isEmpty());

        verify(mongoRepository).findById("NOT_FOUND");
        verifyNoInteractions(mapper);
    }

    @Test
    @DisplayName("Test countByFingerprint returns count")
    void testCountByFingerprintReturnsCount() {

        when(mongoRepository.countByFingerprint("FP")).thenReturn(7L);

        long result = repository.countByFingerprint("FP");

        assertEquals(7L, result);

        verify(mongoRepository).countByFingerprint("FP");
    }
}
