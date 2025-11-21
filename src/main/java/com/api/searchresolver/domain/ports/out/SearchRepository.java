package com.api.searchresolver.domain.ports.out;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;

import java.time.LocalDate;
import java.util.Optional;

public interface SearchRepository {
    void save(SearchId searchId, Search search, String fingerprint);
    Optional<Search> findById(String searchId);
    long countByFingerprint(String fingerprint);
    long countByHotelIdAndCheckInAndCheckOut(String hotelId, LocalDate checkIn, LocalDate checkOut);
}
