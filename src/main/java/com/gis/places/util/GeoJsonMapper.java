package com.gis.places.util;

import com.gis.places.entity.Place;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Maps Place entities to GeoJSON Feature and FeatureCollection (RFC 7946).
 */
@Component
public class GeoJsonMapper {

    public Map<String, Object> toFeature(Place place) {
        Map<String, Object> feature = new LinkedHashMap<>();
        feature.put("type", "Feature");
        feature.put("id", place.getId());
        feature.put("geometry", toPointGeometry(place.getLocation()));
        feature.put("properties", toProperties(place));
        return feature;
    }

    public Map<String, Object> toFeatureCollection(List<Place> places) {
        List<Map<String, Object>> features = places.stream()
                .map(this::toFeature)
                .collect(Collectors.toList());
        Map<String, Object> fc = new LinkedHashMap<>();
        fc.put("type", "FeatureCollection");
        fc.put("features", features);
        return fc;
    }

    private Map<String, Object> toPointGeometry(Point point) {
        if (point == null) {
            return null;
        }
        Coordinate coord = point.getCoordinate();
        Map<String, Object> geometry = new LinkedHashMap<>();
        geometry.put("type", "Point");
        geometry.put("coordinates", new double[]{coord.getX(), coord.getY()});
        return geometry;
    }

    private Map<String, Object> toProperties(Place place) {
        Map<String, Object> props = new LinkedHashMap<>();
        props.put("id", place.getId());
        props.put("uuid", place.getUuid() != null ? place.getUuid().toString() : null);
        props.put("name", place.getName());
        props.put("type", place.getType());
        props.put("active", place.getActive());
        return props;
    }
}
