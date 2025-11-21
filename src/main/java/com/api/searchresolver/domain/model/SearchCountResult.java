package com.api.searchresolver.domain.model;

public record SearchCountResult(
        String searchId,
        Search search,
        long count
) {}