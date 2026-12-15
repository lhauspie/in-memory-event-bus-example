package com.acme.arrival_station_booking.domain.booking;

import java.util.Objects;

public record UserId(String value) {
    public UserId {
        Objects.requireNonNull(value, "value");
    }
}
