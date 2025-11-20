package com.api.searchResolver.domain.model;

import java.time.LocalDate;
import java.util.List;

public record Search(
        String hotelId,
        LocalDate checkIn,
        LocalDate checkOut,
        List<Integer> ages
) {
    public Search {
        if (checkIn.isAfter(checkOut)) {
            throw new IllegalArgumentException("Check-in must be before check-out");
        }
        ages = List.copyOf(ages);
    }
}

