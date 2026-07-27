package com.smartcity.explorer.repository;

import com.smartcity.explorer.entity.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {

    @Query(value = """
            SELECT * FROM places p
            WHERE ST_DWithin(
                p.location::geography,
                ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography,
                :radiusInMeters
            )
            """, nativeQuery = true)
    List<Place> findPlacesWithinRadius(@Param("latitude") double latitude,
                                       @Param("longitude") double longitude,
                                       @Param("radiusInMeters") double radiusInMeters);

    @Query(value = """
            SELECT ST_Distance(
                p.location::geography,
                ST_SetSRID(ST_MakePoint(:longitude, :latitude), 4326)::geography
            )
            FROM places p WHERE p.id = :placeId
            """, nativeQuery = true)
    Double getDistanceToPlaceInMeters(@Param("placeId") Long placeId,
                                      @Param("latitude") double latitude,
                                      @Param("longitude") double longitude);
}
