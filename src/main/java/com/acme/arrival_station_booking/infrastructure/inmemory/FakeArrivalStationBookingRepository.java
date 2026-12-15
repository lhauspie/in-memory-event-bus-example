package com.acme.arrival_station_booking.infrastructure.inmemory;

import com.acme.arrival_station_booking.domain.booking.ArrivalStationBooking;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingId;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingRepository;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Fake : implémentation in-memory, fonctionnelle, du port {@link ArrivalStationBookingRepository}.
 * Contrairement à un mock, elle a un vrai comportement (ce qui est sauvegardé est relu),
 * ce qui la rend utilisable pour des démos et des tests sans base de données.
 */
public final class FakeArrivalStationBookingRepository implements ArrivalStationBookingRepository {

    private final Map<ArrivalStationBookingId, ArrivalStationBooking> bookings = new ConcurrentHashMap<>();

    @Override
    public ArrivalStationBooking get(ArrivalStationBookingId bookingId) {
        Objects.requireNonNull(bookingId, "bookingId");
        ArrivalStationBooking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new NoSuchElementException("No booking with id " + bookingId.value());
        }
        return booking;
    }

    @Override
    public void save(ArrivalStationBooking booking) {
        Objects.requireNonNull(booking, "booking");
        bookings.put(booking.id(), booking);
    }
}
