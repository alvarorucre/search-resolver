package com.api.searchresolver.infrastructure.in.web.controller.DTO.response;

// DTO for search count response with search ID, search data, and count
public record SearchCountResponseDTO(
        String searchId,
        SearchDataDTO search,
        long count
) {}