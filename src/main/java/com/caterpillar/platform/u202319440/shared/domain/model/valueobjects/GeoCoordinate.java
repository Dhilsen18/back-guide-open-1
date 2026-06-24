package com.caterpillar.platform.u202319440.shared.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import lombok.Getter;

/**
 * Value object representing a valid geographic coordinate.
 * Latitude must be between -90 and 90; longitude must be between -180 and 180.
 *
 * @author Dilsen
 * @since 1.0
 */
@Getter
@Embeddable
public class GeoCoordinate {

    private static final double MIN_LATITUDE = -90.0;
    private static final double MAX_LATITUDE = 90.0;
    private static final double MIN_LONGITUDE = -180.0;
    private static final double MAX_LONGITUDE = 180.0;

    private static final String LATITUDE_RANGE_MESSAGE_KEY = "shared.error.geoCoordinate.latitude.range";
    private static final String LONGITUDE_RANGE_MESSAGE_KEY = "shared.error.geoCoordinate.longitude.range";

    private double latitude;
    private double longitude;

    protected GeoCoordinate() {
    }

    /**
     * Creates a geographic coordinate enforcing valid latitude and longitude ranges.
     *
     * @param latitude  latitude value
     * @param longitude longitude value
     */
    public GeoCoordinate(double latitude, double longitude) {
        if (latitude < MIN_LATITUDE || latitude > MAX_LATITUDE) {
            throw new IllegalArgumentException(LATITUDE_RANGE_MESSAGE_KEY);
        }
        if (longitude < MIN_LONGITUDE || longitude > MAX_LONGITUDE) {
            throw new IllegalArgumentException(LONGITUDE_RANGE_MESSAGE_KEY);
        }
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
