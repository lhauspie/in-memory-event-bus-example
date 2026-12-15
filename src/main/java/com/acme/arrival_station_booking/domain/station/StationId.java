package com.acme.arrival_station_booking.domain.station;

import java.util.Objects;

public record StationId(String value) {
    public StationId {
        Objects.requireNonNull(value, "value");
    }
}
