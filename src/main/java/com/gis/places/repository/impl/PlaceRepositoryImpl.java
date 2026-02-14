package com.gis.places.repository.impl;

import com.gis.places.repository.PlaceRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

@Repository
public class PlaceRepositoryImpl implements PlaceRepositoryCustom {

    private static final String DISTANCE_SQL = """
        SELECT ST_Distance(
            ST_SetSRID(ST_MakePoint(:lon1, :lat1), 4326)::geography,
            ST_SetSRID(ST_MakePoint(:lon2, :lat2), 4326)::geography
        )
        """;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public double calculateDistanceMeters(double lat1, double lon1, double lat2, double lon2) {
        Query query = entityManager.createNativeQuery(DISTANCE_SQL);
        query.setParameter("lat1", lat1);
        query.setParameter("lon1", lon1);
        query.setParameter("lat2", lat2);
        query.setParameter("lon2", lon2);
        Object result = query.getSingleResult();
        if (result instanceof Number number) {
            return number.doubleValue();
        }
        throw new IllegalStateException("Unexpected distance result type: " + (result != null ? result.getClass().getName() : "null"));
    }
}
