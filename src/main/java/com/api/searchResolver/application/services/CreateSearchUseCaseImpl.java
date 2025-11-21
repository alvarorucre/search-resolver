package com.api.searchResolver.application.services;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.in.CreateSearchUseCase;
import com.api.searchResolver.domain.ports.out.SearchEventPublisher;
import org.springframework.stereotype.Service;

/**
 * Implementation of the use case to create a new search.
 */
@Service
public class CreateSearchUseCaseImpl implements CreateSearchUseCase {

    private final SearchEventPublisher eventPublisher;

    public CreateSearchUseCaseImpl(SearchEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public SearchId execute(Search search) {
        // Generate a new random ID
        SearchId searchId = SearchId.newId();

        // Publish the event to the event publisher
        eventPublisher.publish(searchId, search);

        return searchId;
    }
}
