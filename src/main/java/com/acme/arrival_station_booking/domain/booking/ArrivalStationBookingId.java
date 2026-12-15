package com.acme.arrival_station_booking.domain.booking;

import java.util.Objects;

public record ArrivalStationBookingId(String value) {
    public ArrivalStationBookingId {
        Objects.requireNonNull(value, "value");
    }
}
