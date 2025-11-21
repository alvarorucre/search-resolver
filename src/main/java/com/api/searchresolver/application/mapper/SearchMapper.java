package com.api.searchresolver.application.mapper;

import com.api.searchresolver.domain.model.Search;
import com.api.searchresolver.infrastructure.in.web.controller.DTO.request.SearchRequestDTO;
import com.api.searchresolver.infrastructure.in.web.controller.DTO.response.SearchDataDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Mapper to convert between SearchRequestDTO/SearchDataDTO and Search domain model
@Component
public class SearchMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Search toDomain(SearchRequestDTO dto) {
        return new Search(
                dto.hotelId(),
                LocalDate.parse(dto.checkIn(), FORMATTER),
                LocalDate.parse(dto.checkOut(), FORMATTER),
                dto.ages()
        );
    }

    public SearchDataDTO toResponse(Search search) {
        return new SearchDataDTO(
                search.hotelId(),
                search.checkIn().format(FORMATTER),
                search.checkOut().format(FORMATTER),
                search.ages()
        );
    }
}