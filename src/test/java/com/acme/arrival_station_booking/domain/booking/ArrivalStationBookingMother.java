package com.acme.arrival_station_booking.domain.booking;

import com.acme.arrival_station_booking.domain.station.StationId;

/**
 * Object Mother : fabrique des {@link ArrivalStationBooking} prêtes à l'emploi, dans chaque statut.
 * Les statuts autres que CONFIRMED sont atteints par les vraies transitions du domaine.
 */
public final class ArrivalStationBookingMother {

    public static final ArrivalStationBookingId BOOKING_ID = new ArrivalStationBookingId("booking-1");
    public static final UserId OWNER = new UserId("user-42");
    public static final StationId ARRIVAL_STATION = new StationId("station-lyon-part-dieu");

    private ArrivalStationBookingMother() {
    }

    public static ArrivalStationBooking confirmed() {
        return new ArrivalStationBooking(BOOKING_ID, OWNER, ARRIVAL_STATION);
    }

    public static ArrivalStationBooking cancelled() {
        ArrivalStationBooking booking = confirmed();
        booking.cancel(OWNER);
        return booking;
    }

    public static ArrivalStationBooking honored() {
        ArrivalStationBooking booking = confirmed();
        booking.honor();
        return booking;
    }

    public static ArrivalStationBooking expired() {
        ArrivalStationBooking booking = confirmed();
        booking.expire();
        return booking;
    }

    public static ArrivalStationBooking withStatus(ArrivalStationBookingStatus status) {
        return switch (status) {
            case CONFIRMED -> confirmed();
            case CANCELLED -> cancelled();
            case HONORED -> honored();
            case EXPIRED -> expired();
        };
    }
}
