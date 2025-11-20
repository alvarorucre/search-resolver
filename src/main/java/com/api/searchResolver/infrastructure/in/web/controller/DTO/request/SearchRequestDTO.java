package com.api.searchResolver.infrastructure.in.web.controller.DTO.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

// DTO for search request with validation annotations
public record SearchRequestDTO(
        @NotBlank String hotelId,
        @NotBlank String checkIn,
        @NotBlank String checkOut,
        @NotEmpty List<Integer> ages
) {
    @AssertTrue(message = "Check-in date must be before check-out date")
    public boolean isCheckInBeforeCheckOut() {
        return checkIn != null && checkOut != null && checkIn.compareTo(checkOut) < 0;
    }
}
