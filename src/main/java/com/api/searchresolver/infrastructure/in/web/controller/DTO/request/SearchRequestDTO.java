package com.api.searchresolver.infrastructure.in.web.controller.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.util.List;

// DTO for search request with validation annotations
public record SearchRequestDTO(
        @NotBlank String hotelId,
        @NotBlank String checkIn,
        @NotBlank String checkOut,
        @NotEmpty List<@Positive Integer> ages
) {
    @Schema(hidden = true)
    @AssertTrue(message = "Check-in date must be before check-out date")
    public boolean isCheckInBeforeCheckOut() {
        return checkIn != null && checkOut != null && checkIn.compareTo(checkOut) < 0;
    }
}
