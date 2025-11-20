package com.api.searchResolver.infrastructure.in.web.controller.DTO.response;

import java.util.List;

// DTO for search data with hotel ID, check-in and check-out dates, and ages list
public record SearchDataDTO(
        String hotelId,
        String checkIn,
        String checkOut,
        List<Integer> ages
) {}
