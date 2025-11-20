package com.api.searchResolver.infrastructure.in.web.controller;


import com.api.searchResolver.infrastructure.in.web.controller.DTO.request.SearchRequestDTO;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchCountResponseDTO;
import com.api.searchResolver.infrastructure.in.web.controller.DTO.response.SearchResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.context.annotation.Description;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface SearchController {


    @Operation(summary = "Create a new hotel availability search")
    @Description("Receives a hotel search request, validates it, assigns a search ID and publishes it to Kafka")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid search request"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<SearchResponseDTO> createSearch(
            @RequestBody SearchRequestDTO request
    );

    @GetMapping("/count")
    @Operation(summary = "Get the number of similar searches")
    @Description("Returns the search details and the number of similar past searches based on the provided search ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search count obtained successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid searchId parameter"),
            @ApiResponse(responseCode = "404", description = "Search ID not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    ResponseEntity<SearchCountResponseDTO> getSearchCount(
            @RequestParam("searchId") String searchId
    );
}
