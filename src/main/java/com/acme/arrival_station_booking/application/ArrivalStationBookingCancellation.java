package com.acme.arrival_station_booking.application;

import com.acme.shared.domain.event.EventPublisher;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBooking;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingId;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingRepository;
import com.acme.arrival_station_booking.domain.booking.UserId;

/**
 * Application service : annulation d'une réservation de station d'arrivée par son propriétaire.
 * Ne connaît que {@link EventPublisher} : il ignore qui réagit à l'annulation.
 */
public class ArrivalStationBookingCancellation {

    private final ArrivalStationBookingRepository bookingRepository;
    private final EventPublisher eventPublisher;

    public ArrivalStationBookingCancellation(ArrivalStationBookingRepository bookingRepository, EventPublisher eventPublisher) {
        this.bookingRepository = bookingRepository;
        this.eventPublisher = eventPublisher;
    }

    public void execute(UserId userId, ArrivalStationBookingId bookingId) {
        ArrivalStationBooking booking = bookingRepository.get(bookingId);
        var event = booking.cancel(userId);
        bookingRepository.save(booking);

        eventPublisher.publish(event);
    }
}
