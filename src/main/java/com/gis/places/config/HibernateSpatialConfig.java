package com.gis.places.config;

import org.geolatte.geom.codec.Wkb;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Provides Wkb.Dialect bean required by Hibernate Spatial's PostGIS geography/geometry
 * JDBC types when they are resolved through the Spring context.
 */
@Configuration
public class HibernateSpatialConfig {

    @Bean
    public Wkb.Dialect wkbDialect() {
        return Wkb.Dialect.POSTGIS_EWKB_1;
    }
}
