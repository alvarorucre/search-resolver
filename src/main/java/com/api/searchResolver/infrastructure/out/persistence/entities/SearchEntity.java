package com.api.searchResolver.infrastructure.out.persistence.entity;

import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "searches")
public class SearchEntity {

    @Id
    private String searchId;

    private String hotelId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private List<Integer> ages;
    private String fingerprint;

    public SearchEntity() {
    }

    public SearchEntity(String searchId,
                        String hotelId,
                        LocalDate checkIn,
                        LocalDate checkOut,
                        List<Integer> ages,
                        String fingerprint) {
        this.searchId = searchId;
        this.hotelId = hotelId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.ages = ages;
        this.fingerprint = fingerprint;
    }

    public String getSearchId() {
        return searchId;
    }

    public String getHotelId() {
        return hotelId;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public List<Integer> getAges() {
        return ages;
    }

    public String getFingerprint() {
        return fingerprint;
    }
}
