package com.api.searchresolver.application.mapper;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;
import com.api.searchresolver.infrastructure.out.persistence.entity.SearchEntity;
import org.springframework.stereotype.Component;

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
