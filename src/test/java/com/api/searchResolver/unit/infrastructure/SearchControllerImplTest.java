package com.api.searchResolver.unit.infrastructure;

import com.api.searchResolver.application.mapper.SearchMapper;
import com.api.searchResolver.domain.model.Search;
import com.api.searchResolver.domain.model.SearchCountResult;
import com.api.searchResolver.domain.model.SearchId;
import com.api.searchResolver.domain.ports.in.CreateSearchUseCase;
import com.api.searchResolver.domain.ports.in.GetSearchCountUseCase;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.request.SearchRequestDTO;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchDataDTO;
import com.api.searchResolver.infrastructure.in.web.controller.impl.SearchControllerImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.*;
@WebMvcTest(SearchControllerImpl.class)
@ExtendWith(SpringExtension.class)
class SearchControllerImplTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateSearchUseCase createSearchUseCase;

    @MockitoBean
    private GetSearchCountUseCase getSearchCountUseCase;

    @MockitoBean
    private SearchMapper searchMapper;

    @Test
    @DisplayName("Test createSearch_ReturnsSearchId")
    void testCreateSearchReturnsSearchId() throws Exception {

        SearchRequestDTO requestDTO = new SearchRequestDTO(
                "HOTEL123",
                "29/12/2023",
                "31/12/2023",
                List.of(10, 20)
        );

        Search search = new Search(
                "HOTEL123",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(10, 20)
        );

        when(searchMapper.toDomain(requestDTO)).thenReturn(search);
        when(createSearchUseCase.execute(search)).thenReturn(new SearchId("ABC123"));

        mockMvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "hotelId": "HOTEL123",
                                  "checkIn": "29/12/2023",
                                  "checkOut": "31/12/2023",
                                  "ages": [10, 20]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.searchId").value("ABC123"));
    }


    @Test
    @DisplayName("Test getSearchCount_ReturnsCountAndSearchData")
    void testGetSearchCountReturnsCountAndSearchData() throws Exception {

        String searchId = "XYZ789";

        Search search = new Search(
                "HOTEL555",
                LocalDate.of(2023, 11, 10),
                LocalDate.of(2023, 11, 12),
                List.of(5, 12)
        );

        SearchDataDTO dto = new SearchDataDTO(
                "HOTEL555",
                "10/11/2023",
                "12/11/2023",
                List.of(5, 12)
        );

        SearchCountResult result = new SearchCountResult(
                searchId,
                search,
                42
        );

        when(getSearchCountUseCase.executeCount(searchId)).thenReturn(result);
        when(searchMapper.toResponse(search)).thenReturn(dto);

        mockMvc.perform(get("/search/count")
                        .param("searchId", searchId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.searchId").value("XYZ789"))
                .andExpect(jsonPath("$.count").value(42))
                .andExpect(jsonPath("$.search.hotelId").value("HOTEL555"))
                .andExpect(jsonPath("$.search.checkIn").value("10/11/2023"))
                .andExpect(jsonPath("$.search.checkOut").value("12/11/2023"))
                .andExpect(jsonPath("$.search.ages[0]").value(5));
    }

    @Test
    @DisplayName("Test createSearch_ReturnsBadRequestOnInvalidInput")
    void testCreateSearchReturnsBadRequestOnInvalidInput() throws Exception {

        mockMvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "hotelId": "",
                              "checkIn": "",
                              "checkOut": "",
                              "ages": []
                            }
                            """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"))
                .andExpect(jsonPath("$.details").isArray())
                .andExpect(jsonPath("$.details.length()").value(5));
    }

    @Test
    @DisplayName("Test createSearch returns InternalServerError when date format is invalid")
    void testCreateSearchReturnsInternalServerErrorWhenDateFormatIsInvalid() throws Exception {

        when(searchMapper.toDomain(any())).thenThrow(new java.time.format.DateTimeParseException(
                "Invalid date format", "2023/12/29", 0));

        mockMvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "hotelId": "HOTEL123",
                          "checkIn": "2023/12/29", 
                          "checkOut": "2023/12/31",
                          "ages": [10, 20]
                        }
                        """))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("DateTimeParseException"))
                .andExpect(jsonPath("$.message").value("Invalid date format"));
    }

}