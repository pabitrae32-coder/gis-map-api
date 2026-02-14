package com.gis.places.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private Api api = new Api();
    private Cors cors = new Cors();
    private Place place = new Place();

    public Api getApi() {
        return api;
    }

    public void setApi(Api api) {
        this.api = api;
    }

    public Cors getCors() {
        return cors;
    }

    public void setCors(Cors cors) {
        this.cors = cors;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public static class Api {
        private String basePath = "/api";

        public String getBasePath() {
            return basePath;
        }

        public void setBasePath(String basePath) {
            this.basePath = basePath;
        }
    }

    public static class Cors {
        private List<String> allowedOrigins = List.of(
                "http://localhost:5173",
                "http://localhost:3000",
                "https://gismap.epabitra.com",
                "https://www.gismap.epabitra.com"
        );

        public List<String> getAllowedOrigins() {
            return allowedOrigins;
        }

        public void setAllowedOrigins(List<String> allowedOrigins) {
            this.allowedOrigins = allowedOrigins != null ? allowedOrigins : List.of();
        }
    }

    public static class Place {
        private double defaultRadiusKm = 5.0;
        private double maxRadiusKm = 100.0;
        private int maxNameLength = 255;
        private int maxTypeLength = 100;

        public double getDefaultRadiusKm() {
            return defaultRadiusKm;
        }

        public void setDefaultRadiusKm(double defaultRadiusKm) {
            this.defaultRadiusKm = defaultRadiusKm;
        }

        public double getMaxRadiusKm() {
            return maxRadiusKm;
        }

        public void setMaxRadiusKm(double maxRadiusKm) {
            this.maxRadiusKm = maxRadiusKm;
        }

        public int getMaxNameLength() {
            return maxNameLength;
        }

        public void setMaxNameLength(int maxNameLength) {
            this.maxNameLength = maxNameLength;
        }

        public int getMaxTypeLength() {
            return maxTypeLength;
        }

        public void setMaxTypeLength(int maxTypeLength) {
            this.maxTypeLength = maxTypeLength;
        }
    }
}
