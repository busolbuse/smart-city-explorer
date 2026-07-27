package com.smartcity.explorer.mapper;

import com.smartcity.explorer.dto.PlaceRequestDTO;
import com.smartcity.explorer.dto.PlaceResponseDTO;
import com.smartcity.explorer.entity.Place;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Component;

@Component
public class PlaceMapper {

    private final GeometryFactory geometryFactory;

    public PlaceMapper() {
        // SRID 4326 for WGS84
        this.geometryFactory = new GeometryFactory(new org.locationtech.jts.geom.PrecisionModel(), 4326);
    }

    public Place toEntity(PlaceRequestDTO requestDTO) {
        if (requestDTO == null) {
            return null;
        }

        Point location = null;
        if (requestDTO.getLongitude() != null && requestDTO.getLatitude() != null) {
            location = geometryFactory.createPoint(new Coordinate(requestDTO.getLongitude(), requestDTO.getLatitude()));
        }

        return Place.builder()
                .name(requestDTO.getName())
                .category(requestDTO.getCategory())
                .location(location)
                .build();
    }

    public PlaceResponseDTO toResponseDTO(Place place, Double distanceInMeters) {
        if (place == null) {
            return null;
        }

        Double lat = null;
        Double lng = null;

        if (place.getLocation() != null) {
            lat = place.getLocation().getY();
            lng = place.getLocation().getX();
        }

        return PlaceResponseDTO.builder()
                .id(place.getId())
                .name(place.getName())
                .category(place.getCategory())
                .latitude(lat)
                .longitude(lng)
                .distanceInMeters(distanceInMeters)
                .build();
    }
}
