package com.acme.arrival_station_booking.infrastructure.inmemory;

import com.acme.arrival_station_booking.domain.station.Station;
import com.acme.arrival_station_booking.domain.station.StationId;
import com.acme.arrival_station_booking.domain.station.StationRepository;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Fake : implémentation in-memory, fonctionnelle, du port {@link StationRepository}.
 * Contrairement à un mock, elle a un vrai comportement (ce qui est sauvegardé est relu),
 * ce qui la rend utilisable pour des démos et des tests sans base de données.
 */
public final class FakeStationRepository implements StationRepository {

    private final Map<StationId, Station> stations = new ConcurrentHashMap<>();

    @Override
    public Station get(StationId stationId) {
        Objects.requireNonNull(stationId, "stationId");
        Station station = stations.get(stationId);
        if (station == null) {
            throw new NoSuchElementException("No station with id " + stationId.value());
        }
        return station;
    }

    @Override
    public void save(Station station) {
        Objects.requireNonNull(station, "station");
        stations.put(station.id(), station);
    }
}
