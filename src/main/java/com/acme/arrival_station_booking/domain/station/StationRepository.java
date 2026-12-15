package com.acme.arrival_station_booking.domain.station;

/** Port. Implémentation in-memory : {@code infrastructure.inmemory.FakeStationRepository}. */
public interface StationRepository {

    Station get(StationId stationId);

    void save(Station station);
}
