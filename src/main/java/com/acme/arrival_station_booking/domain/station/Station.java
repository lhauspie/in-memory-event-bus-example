package com.acme.arrival_station_booking.domain.station;

import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingId;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Agrégat Station : une station avec un nombre fixe de créneaux, chacun occupé par une réservation de station d'arrivée.
 * Invariant : jamais plus de créneaux occupés que la capacité, et un seul créneau par réservation de station d'arrivée.
 */
public final class Station {

    private final StationId id;
    private final int capacity;
    private final Set<ArrivalStationBookingId> occupiedSlots = new HashSet<>();

    public Station(StationId id, int capacity) {
        this.id = Objects.requireNonNull(id, "id");
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive, got " + capacity);
        }
        this.capacity = capacity;
    }

    public StationId id() {
        return id;
    }

    public int capacity() {
        return capacity;
    }

    public int availableSlots() {
        return capacity - occupiedSlots.size();
    }

    /**
     * Réserve un créneau pour {@code bookingId}.
     *
     * @throws IllegalStateException si la station est pleine ou si la réservation de station d'arrivée a déjà un créneau
     */
    public void bookSlot(ArrivalStationBookingId bookingId) {
        Objects.requireNonNull(bookingId, "bookingId");
        if (occupiedSlots.contains(bookingId)) {
            throw new IllegalStateException(
                    "Booking " + bookingId.value() + " already has a slot at station " + id.value());
        }
        if (availableSlots() == 0) {
            throw new IllegalStateException("Station " + id.value() + " is full");
        }
        occupiedSlots.add(bookingId);
    }

    /**
     * Libère le créneau occupé par {@code bookingId}.
     *
     * @throws IllegalStateException si la réservation de station d'arrivée n'occupe aucun créneau dans cette station
     */
    public void releaseSlot(ArrivalStationBookingId bookingId) {
        Objects.requireNonNull(bookingId, "bookingId");
        if (!occupiedSlots.remove(bookingId)) {
            throw new IllegalStateException(
                    "Booking " + bookingId.value() + " has no slot at station " + id.value());
        }
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Station other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Station[id=" + id.value() + ", availableSlots=" + availableSlots() + "/" + capacity + "]";
    }
}
