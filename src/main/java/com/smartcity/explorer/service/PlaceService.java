package com.smartcity.explorer.service;

import com.smartcity.explorer.document.PlaceIndex;
import com.smartcity.explorer.entity.Place;
import com.smartcity.explorer.repository.PlaceRepository;
import com.smartcity.explorer.repository.PlaceSearchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PlaceService {

    private final PlaceRepository placeRepository;
    private final PlaceSearchRepository placeSearchRepository;

    @Transactional
    public Place savePlace(Place place) {
        Place savedPlace = placeRepository.save(place);
        indexPlaceToElasticsearch(savedPlace);
        return savedPlace;
    }

    @Transactional
    public List<Place> saveAllPlaces(List<Place> places) {
        List<Place> savedPlaces = placeRepository.saveAll(places);
        savedPlaces.forEach(this::indexPlaceToElasticsearch);
        return savedPlaces;
    }

    public List<Place> findNearbyPlaces(double lat, double lng, double radiusMeters) {
        return placeRepository.findPlacesWithinRadius(lat, lng, radiusMeters);
    }

    public List<PlaceIndex> searchPlaces(String keyword) {
        return placeSearchRepository.findByNameContainingIgnoreCase(keyword);
    }

    public Double getDistanceToPlaceInMeters(Long placeId, double lat, double lng) {
        return placeRepository.getDistanceToPlaceInMeters(placeId, lat, lng);
    }

    private void indexPlaceToElasticsearch(Place place) {
        try {
            PlaceIndex placeIndex = PlaceIndex.builder()
                    .id(place.getId().toString())
                    .name(place.getName())
                    .category(place.getCategory())
                    .latitude(place.getLocation() != null ? place.getLocation().getY() : null)
                    .longitude(place.getLocation() != null ? place.getLocation().getX() : null)
                    .build();
            placeSearchRepository.save(placeIndex);
            log.info("Indexed place to Elasticsearch: id={}, name={}", placeIndex.getId(), placeIndex.getName());
        } catch (Exception e) {
            log.error("Failed to index place to Elasticsearch: id={}. Error: {}", place.getId(), e.getMessage());
        }
    }
}
