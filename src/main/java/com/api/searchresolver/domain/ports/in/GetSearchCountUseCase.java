package com.api.searchresolver.domain.ports.in;

import com.api.searchresolver.domain.model.SearchCountResult;

public interface GetSearchCountUseCase {
    SearchCountResult executeCount(String searchId);

}
