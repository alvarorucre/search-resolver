package com.api.searchresolver.domain.model;

import java.util.UUID;

public record SearchId(String value) {

    public SearchId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("SearchId cannot be null or empty");
        }
    }

    public static SearchId newId() {
        return new SearchId(UUID.randomUUID().toString());
    }
}
