package com.api.searchresolver.application.events;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.domain.model.SearchId;

import java.util.List;

public record SearchEvent(
        String searchId,
        String hotelId,
        String checkIn,
        String checkOut,
        List<Integer> ages
) {
    public static SearchEvent from(SearchId id, Search search) {
        return new SearchEvent(
                id.value(),
                search.hotelId(),
                search.checkIn().toString(),
                search.checkOut().toString(),
                search.ages()
        );
    }
}