package com.api.searchResolver.domain;

import com.api.searchResolver.domain.model.SearchId;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SearchIdTest {

    @Test
    @DisplayName("SearchId throws when value is null")
    void testSearchIdNull() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new SearchId(null)
        );

        assertEquals("SearchId cannot be null or empty", ex.getMessage());
    }

    @Test
    @DisplayName("SearchId throws when value is blank")
    void testSearchIdBlank() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new SearchId("   ")
        );

        assertEquals("SearchId cannot be null or empty", ex.getMessage());
    }

    @Test
    @DisplayName("SearchId allows valid value")
    void testSearchIdValid() {
        SearchId id = new SearchId("abc123");
        assertEquals("abc123", id.value());
    }

}
