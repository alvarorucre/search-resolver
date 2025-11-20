package com.api.searchResolver.infrastructure.out.persistence.repository.mongodb;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoSearchRepository extends MongoRepository<com.api.searchResolver.infrastructure.out.persistence.entity.SearchEntity, String> {
    long countByFingerprint(String fingerprint);
}