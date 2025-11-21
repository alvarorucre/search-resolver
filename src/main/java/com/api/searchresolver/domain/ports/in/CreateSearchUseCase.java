package com.api.searchresolver.domain.ports.in;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;

public interface CreateSearchUseCase {
    SearchId execute(Search search);
}
