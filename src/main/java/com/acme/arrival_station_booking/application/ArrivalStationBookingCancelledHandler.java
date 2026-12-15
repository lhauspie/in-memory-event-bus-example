package com.acme.arrival_station_booking.application;

import com.acme.shared.domain.event.EventSubscriber;
import com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingCancelled;

/**
 * Event handler : traduit l'événement {@link ArrivalStationBookingCancelled}
 * en un appel à l'application service {@link StationSlotRelease}.
 */
public final class ArrivalStationBookingCancelledHandler {

    private final StationSlotRelease stationSlotRelease;

    public ArrivalStationBookingCancelledHandler(EventSubscriber eventSubscriber, StationSlotRelease stationSlotRelease) {
        this.stationSlotRelease = stationSlotRelease;
        eventSubscriber.subscribe(ArrivalStationBookingCancelled.class, this::handle);
    }

    void handle(ArrivalStationBookingCancelled event) {
        stationSlotRelease.execute(event.stationId(), event.bookingId());
    }
}
