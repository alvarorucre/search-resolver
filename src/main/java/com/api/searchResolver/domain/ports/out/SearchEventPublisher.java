package com.api.searchResolver.domain.ports.out;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;

public interface SearchEventPublisher {
    void publish(SearchId id, Search search);
}
