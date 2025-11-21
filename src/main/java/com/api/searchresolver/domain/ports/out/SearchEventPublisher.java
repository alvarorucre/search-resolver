package com.api.searchresolver.domain.ports.out;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;

public interface SearchEventPublisher {
    void publish(SearchId id, Search search);
}
