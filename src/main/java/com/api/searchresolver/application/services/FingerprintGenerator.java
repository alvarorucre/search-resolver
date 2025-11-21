package com.api.searchresolver.application.services;

import com.api.searchresolver.domain.model.Search;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Generates a unique fingerprint for a Search object based on its attributes.
 * The fingerprint is a string that combines the hotel ID, check-in date, check-out date
 */
@Component
public class FingerprintGenerator {
    public String generate(Search search) {

        // Ensure same order, otherwise fingerprints will differ for same ages in different order
        List<Integer> sortedAges = search.ages().stream()
                .sorted()
                .toList();

        String agesPart = sortedAges.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("-"));

        return "%s|%s|%s|%s".formatted(
                search.hotelId(),
                search.checkIn(),
                search.checkOut(),
                agesPart
        );
    }

}
