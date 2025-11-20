package com.api.searchResolver.domain.ports.out;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;

import java.util.Optional;

public interface SearchRepository {
    void save(SearchId searchId, Search search, String fingerprint);
    Optional<Search> findById(String searchId);
    long countByFingerprint(String fingerprint);
}
