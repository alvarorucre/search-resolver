package com.api.searchResolver.application.mapper;

import org.springframework.stereotype.Component;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.infrastructure.out.persistence.entity.SearchEntity;

// Mapper to convert between Search domain model and SearchEntity persistence model
@Component
public class SearchPersistenceMapper {

    public SearchEntity toEntity(SearchId id, Search search, String fingerprint) {
        return new SearchEntity(
                id.value(),
                search.hotelId(),
                search.checkIn(),
                search.checkOut(),
                search.ages(),
                fingerprint
        );
    }

    public Search toDomain(SearchEntity entity) {
        return new Search(
                entity.getHotelId(),
                entity.getCheckIn(),
                entity.getCheckOut(),
                entity.getAges()
        );
    }
}
