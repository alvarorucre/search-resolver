package com.api.searchResolver.domain.ports.in;

import com.api.searchResolver.domain.model.SearchCountResult;

public interface GetSearchCountUseCase {
    SearchCountResult executeCount(String searchId);

}
