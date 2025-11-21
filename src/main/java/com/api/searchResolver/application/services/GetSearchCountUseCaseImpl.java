
package com.api.searchResolver.application.services;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchCountResult;
import com.api.searchResolver.domain.ports.in.GetSearchCountUseCase;
import com.api.searchResolver.domain.ports.out.SearchRepository;
import org.springframework.stereotype.Service;

/**
 * Implementation of the use case to get the count of similar searches based on fingerprint.
 */
@Service
public class GetSearchCountUseCaseImpl implements GetSearchCountUseCase {

    private final SearchRepository searchRepository;
    private final FingerprintGenerator fingerprintGenerator;

    public GetSearchCountUseCaseImpl(SearchRepository searchRepository,
                                     FingerprintGenerator fingerprintGenerator) {
        this.searchRepository = searchRepository;
        this.fingerprintGenerator = fingerprintGenerator;
    }

    @Override
    public SearchCountResult executeCount(String searchId) {

        // Retrieve search from DB
        Search search = searchRepository.findById(searchId)
                .orElseThrow(() -> new IllegalArgumentException("Search not found: " + searchId));

        // Generate fingerprint
        String fingerprint = fingerprintGenerator.generate(search);

        // Count similar searches
        long count = searchRepository.countByFingerprint(fingerprint);

        // Build result
        return new SearchCountResult(searchId, search, count);
    }
}
