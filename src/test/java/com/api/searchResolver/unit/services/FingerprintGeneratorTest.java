package com.api.searchResolver.unit.services;


import com.api.searchResolver.application.services.FingerprintGenerator;
import com.api.searchResolver.domain.model.Search;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FingerprintGeneratorTest {

    private final FingerprintGenerator generator = new FingerprintGenerator();

    @Test
    @DisplayName("Test generate returns deterministic fingerprint")
    void testGenerate_ReturnsDeterministicFingerprint() {

        Search search1 = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(30, 1, 25)
        );

        Search search2 = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(25, 1, 30)
        );

        String fingerprint1 = generator.generate(search1);
        String fingerprint2 = generator.generate(search2);

        assertAll(
                () -> assertNotNull(fingerprint1),
                () -> assertNotNull(fingerprint2),
                () -> assertEquals(fingerprint1, fingerprint2),
                () -> assertTrue(fingerprint1.contains("HOTEL123")),
                () -> assertTrue(fingerprint1.contains("2023-12-29")),
                () -> assertTrue(fingerprint1.contains("2023-12-31")),
                () -> assertTrue(fingerprint1.endsWith("1-25-30"))
        );
    }
}

