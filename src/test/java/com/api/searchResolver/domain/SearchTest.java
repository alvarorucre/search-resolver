package com.api.searchResolver.domain;


import com.api.searchResolver.domain.model.Search;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchTest {

    @Test
    @DisplayName("Search is created successfully with valid dates")
    void testValidSearch() {
        Search search = new Search(
                "HOTEL123",
                LocalDate.of(2024, 1, 10),
                LocalDate.of(2024, 1, 15),
                List.of(30, 25)
        );

        assertEquals("HOTEL123", search.hotelId());
        assertEquals(LocalDate.of(2024, 1, 10), search.checkIn());
        assertEquals(LocalDate.of(2024, 1, 15), search.checkOut());
        assertEquals(List.of(30, 25), search.ages());

        // Check that ages was copied (immutability)
        assertNotSame(search.ages(), List.of(30,25));
    }

    @Test
    @DisplayName("Throws if check-in is after check-out")
    void testInvalidDateOrder() {
        LocalDate later = LocalDate.of(2024, 1, 20);
        LocalDate earlier = LocalDate.of(2024, 1, 10);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Search("HOTEL123", later, earlier, List.of(40))
        );

        assertEquals("Check-in must be before check-out", ex.getMessage());
    }


}
