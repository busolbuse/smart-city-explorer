package com.smartcity.explorer.controller;

import com.smartcity.explorer.document.PlaceIndex;
import com.smartcity.explorer.dto.PlaceRequestDTO;
import com.smartcity.explorer.dto.PlaceResponseDTO;
import com.smartcity.explorer.entity.Place;
import com.smartcity.explorer.mapper.PlaceMapper;
import com.smartcity.explorer.service.PlaceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/places")
@RequiredArgsConstructor
@Tag(name = "Place API", description = "Endpoints for managing and searching places")
public class PlaceController {

    private final PlaceService placeService;
    private final PlaceMapper placeMapper;

    @Operation(summary = "Find nearby places", description = "Finds places within a specific radius (in meters) from a given coordinate.")
    @ApiResponse(responseCode = "200", description = "Successful operation")
    @GetMapping("/nearby")
    public ResponseEntity<List<PlaceResponseDTO>> getNearbyPlaces(
            @RequestParam("lat") double lat,
            @RequestParam("lng") double lng,
            @RequestParam("radiusMeters") double radiusMeters) {
        List<Place> places = placeService.findNearbyPlaces(lat, lng, radiusMeters);
        List<PlaceResponseDTO> responseDTOs = places.stream()
                .map(place -> {
                    Double distance = placeService.getDistanceToPlaceInMeters(place.getId(), lat, lng);
                    return placeMapper.toResponseDTO(place, distance);
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Search places by name", description = "Performs a fuzzy search on place names using Elasticsearch.")
    @ApiResponse(responseCode = "200", description = "Successful operation")
    @GetMapping("/search")
    public ResponseEntity<List<PlaceResponseDTO>> searchPlaces(@RequestParam("query") String query) {
        List<PlaceIndex> places = placeService.searchPlaces(query);
        List<PlaceResponseDTO> responseDTOs = places.stream()
                .map(index -> PlaceResponseDTO.builder()
                        .id(Long.valueOf(index.getId()))
                        .name(index.getName())
                        .category(index.getCategory())
                        .latitude(index.getLatitude())
                        .longitude(index.getLongitude())
                        .distanceInMeters(null)
                        .build())
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @Operation(summary = "Create a new place", description = "Creates a new place and indexes it in both PostGIS and Elasticsearch.")
    @ApiResponse(responseCode = "200", description = "Place created successfully")
    @PostMapping
    public ResponseEntity<PlaceResponseDTO> createPlace(@RequestBody PlaceRequestDTO requestDTO) {
        Place placeToSave = placeMapper.toEntity(requestDTO);
        Place savedPlace = placeService.savePlace(placeToSave);
        return ResponseEntity.ok(placeMapper.toResponseDTO(savedPlace, null));
    }
}
