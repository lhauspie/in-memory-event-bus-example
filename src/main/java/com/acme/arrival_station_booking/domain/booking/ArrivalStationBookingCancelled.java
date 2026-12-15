package com.acme.arrival_station_booking.domain.booking;

import com.acme.shared.domain.event.Event;
import com.acme.arrival_station_booking.domain.station.StationId;

/**
 * Domain event : la réservation de la station d'arrivée a été annulée.
 */
public record ArrivalStationBookingCancelled(
        UserId userId,
        ArrivalStationBookingId bookingId,
        StationId stationId
) implements Event {
}
