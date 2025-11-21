package com.api.searchresolver.infrastructure.out.persistence.repository.mongodb;

import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface MongoSearchRepository extends MongoRepository<com.api.searchresolver.infrastructure.out.persistence.entity.SearchEntity, String> {
    long countByFingerprint(String fingerprint);

    @Aggregation(pipeline = {
            "{ $match: { hotelId: ?0, checkIn: ?1, checkOut: ?2 } }",
            "{ $count: 'total' }"
    })
    Long countSearches(String hotelId, LocalDate checkIn, LocalDate checkOut);
}