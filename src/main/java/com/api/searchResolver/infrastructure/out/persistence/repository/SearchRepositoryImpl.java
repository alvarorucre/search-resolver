package com.api.searchResolver.infrastructure.out.persistence.repository;

import com.api.searchResolver.application.mapper.SearchPersistenceMapper;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.out.SearchRepository;
import com.api.searchResolver.infrastructure.out.persistence.repository.mongodb.MongoSearchRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Implementation of SearchRepository using MongoDB for persistence.
 */
@Component
public class SearchRepositoryImpl implements SearchRepository {

    private final MongoSearchRepository mongoRepository;
    private final SearchPersistenceMapper mapper;

    public SearchRepositoryImpl(MongoSearchRepository mongoRepository,
                                SearchPersistenceMapper mapper) {
        this.mongoRepository = mongoRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(SearchId id, Search search, String fingerprint) {
        var entity = mapper.toEntity(id, search, fingerprint);
        mongoRepository.save(entity);
    }

    @Override
    public Optional<Search> findById(String searchId) {
        return mongoRepository.findById(searchId)
                .map(mapper::toDomain);
    }

    @Override
    public long countByFingerprint(String fingerprint) {
        return mongoRepository.countByFingerprint(fingerprint);
    }

}
