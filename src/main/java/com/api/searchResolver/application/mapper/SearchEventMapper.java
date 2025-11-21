package com.api.searchResolver.application.mapper;

import com.api.searchResolver.application.events.SearchEvent;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Mapper to convert between Search domain model and SearchEvent
@Component
public class SearchEventMapper {

    private static final DateTimeFormatter REQUEST_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public SearchEvent toEvent(SearchId id, Search search) {
        return new SearchEvent(
                id.value(),
                search.hotelId(),
                search.checkIn().format(REQUEST_FORMATTER),
                search.checkOut().format(REQUEST_FORMATTER),
                search.ages()
        );
    }


    public Search toDomain(SearchEvent event) {
        return new Search(
                event.hotelId(),
                LocalDate.parse(event.checkIn()),   // ISO: 2023-12-29
                LocalDate.parse(event.checkOut()),
                event.ages()
        );
    }

    public SearchId toSearchId(SearchEvent event) {
        return new SearchId(event.searchId());
    }
}
