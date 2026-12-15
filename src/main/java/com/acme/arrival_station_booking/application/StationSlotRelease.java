package com.acme.arrival_station_booking.application;

import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingId;
import com.acme.arrival_station_booking.domain.station.Station;
import com.acme.arrival_station_booking.domain.station.StationId;
import com.acme.arrival_station_booking.domain.station.StationRepository;

/**
 * Application service : libère le créneau occupé par une réservation de station d'arrivée.
 * Indépendant du bus : il peut être appelé par un handler, un contrôleur, un batch...
 */
public class StationSlotRelease {

    private final StationRepository stationRepository;

    public StationSlotRelease(StationRepository stationRepository) {
        this.stationRepository = stationRepository;
    }

    public void execute(StationId stationId, ArrivalStationBookingId bookingId) {
        Station station = stationRepository.get(stationId);
        station.releaseSlot(bookingId);
        stationRepository.save(station);
    }
}
