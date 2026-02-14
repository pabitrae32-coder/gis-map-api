package com.gis.places.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DistanceResponse {

    private double distanceKm;
    private Double distanceMeters;

    public DistanceResponse(double distanceKm) {
        this.distanceKm = distanceKm;
        this.distanceMeters = Math.round(distanceKm * 1000.0 * 100) / 100.0;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Double getDistanceMeters() {
        return distanceMeters;
    }

    public void setDistanceMeters(Double distanceMeters) {
        this.distanceMeters = distanceMeters;
    }
}
