package com.acme.arrival_station_booking.domain.booking;

/** Port. Implémentation in-memory : {@code infrastructure.inmemory.FakeArrivalStationBookingRepository}. */
public interface ArrivalStationBookingRepository {

    ArrivalStationBooking get(ArrivalStationBookingId bookingId);

    void save(ArrivalStationBooking booking);
}
