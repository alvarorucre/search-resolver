package com.api.searchResolver.domain.model;

public record SearchCountResult(
        String searchId,
        Search search,
        long count
) {}