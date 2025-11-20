package com.api.searchResolver.domain.ports.in;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;

public interface CreateSearchUseCase {
    SearchId execute(Search search);
}
