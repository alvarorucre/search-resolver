package com.api.searchResolver.infrastructure.in.web.controller.impl;

import com.api.searchResolver.domain.ports.in.CreateSearchUseCase;
import com.api.searchResolver.domain.ports.in.GetSearchCountUseCase;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.request.SearchRequestDTO;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchCountResponseDTO;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchResponseDTO;
import com.api.searchResolver.infrastructure.in.web.controller.SearchController;
import com.api.searchResolver.application.mapper.SearchMapper;
import io.micrometer.core.annotation.Timed;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchControllerImpl implements SearchController {

    private final CreateSearchUseCase createSearchUseCase;
    private final GetSearchCountUseCase getSearchCountUseCase;
    private final SearchMapper searchMapper;

    public SearchControllerImpl(CreateSearchUseCase createSearchUseCase,
                                GetSearchCountUseCase getSearchCountUseCase,
                                SearchMapper searchMapper) {
        this.createSearchUseCase = createSearchUseCase;
        this.getSearchCountUseCase = getSearchCountUseCase;
        this.searchMapper = searchMapper;
    }

    @Override
    @Timed(value = "search.create", description = "Time taken to create a search")
    @PostMapping()
    public ResponseEntity<SearchResponseDTO> createSearch(@Valid @RequestBody SearchRequestDTO request) {
        var search = searchMapper.toDomain(request);
        var searchId = createSearchUseCase.execute(search);
        var responseDTO = new SearchResponseDTO(searchId.value());
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    @Timed(value = "search.count", description = "Time taken to get search count")
    @GetMapping("/count")
    public ResponseEntity<SearchCountResponseDTO> getSearchCount(@Valid @RequestParam("searchId") String searchId) {
        var result = getSearchCountUseCase.executeCount(searchId);
        var searchDataDTO = searchMapper.toResponse(result.search());
        var responseDTO = new SearchCountResponseDTO(
                result.searchId(),
                searchDataDTO,
                result.count()
        );
        return ResponseEntity.ok(responseDTO);
    }
}