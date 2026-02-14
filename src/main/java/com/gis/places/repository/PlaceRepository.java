package com.gis.places.repository;

import com.gis.places.entity.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long>, PlaceRepositoryCustom {

    List<Place> findAllByActiveTrue();

    @Query(value = """
        SELECT p.* FROM place p
        WHERE p.active = true
        AND ST_DWithin(
            p.location,
            ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography,
            :radiusMeters
        )
        ORDER BY ST_Distance(p.location, ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography)
        """, nativeQuery = true)
    List<Place> findNearbyActive(@Param("lat") double lat, @Param("lon") double lon, @Param("radiusMeters") double radiusMeters);

    @Query(value = """
        SELECT p.* FROM place p
        WHERE p.active = true
        ORDER BY p.location <-> ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography
        LIMIT 1
        """, nativeQuery = true)
    Optional<Place> findNearestActive(@Param("lat") double lat, @Param("lon") double lon);

    Optional<Place> findByUuidAndActiveTrue(UUID uuid);
}
