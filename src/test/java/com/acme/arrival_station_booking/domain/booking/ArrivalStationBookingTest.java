package com.acme.arrival_station_booking.domain.booking;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingMother.OWNER;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.CANCELLED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.CONFIRMED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.EXPIRED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.HONORED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrivalStationBookingTest {

    @Test
    void a_new_booking_is_confirmed() {
        assertEquals(CONFIRMED, ArrivalStationBookingMother.confirmed().status());
    }

    // --- Depuis CONFIRMED : OK ---

    @Test
    void a_confirmed_booking_can_be_cancelled() {
        ArrivalStationBooking booking = ArrivalStationBookingMother.confirmed();

        booking.cancel(OWNER);

        assertEquals(CANCELLED, booking.status());
    }

    @Test
    void a_confirmed_booking_can_be_honored() {
        ArrivalStationBooking booking = ArrivalStationBookingMother.confirmed();

        booking.honor();

        assertEquals(HONORED, booking.status());
    }

    @Test
    void a_confirmed_booking_can_expire() {
        ArrivalStationBooking booking = ArrivalStationBookingMother.confirmed();

        booking.expire();

        assertEquals(EXPIRED, booking.status());
    }

    // --- Propriété ---

    @Test
    void only_the_owner_can_cancel() {
        ArrivalStationBooking booking = ArrivalStationBookingMother.confirmed();

        assertThrows(IllegalArgumentException.class, () -> booking.cancel(new UserId("someone-else")));
        assertEquals(CONFIRMED, booking.status());
    }

    // --- Depuis CANCELLED, HONORED ou EXPIRED : KO ---

    @ParameterizedTest(name = "{0} -> cancel : KO")
    @EnumSource(names = {"CANCELLED", "HONORED", "EXPIRED"})
    void a_finished_booking_cannot_be_cancelled(ArrivalStationBookingStatus status) {
        ArrivalStationBooking booking = ArrivalStationBookingMother.withStatus(status);

        assertThrows(IllegalStateException.class, () -> booking.cancel(OWNER));
        assertEquals(status, booking.status());
    }

    @ParameterizedTest(name = "{0} -> honor : KO")
    @EnumSource(names = {"CANCELLED", "HONORED", "EXPIRED"})
    void a_finished_booking_cannot_be_honored(ArrivalStationBookingStatus status) {
        ArrivalStationBooking booking = ArrivalStationBookingMother.withStatus(status);

        assertThrows(IllegalStateException.class, () -> booking.honor());
        assertEquals(status, booking.status());
    }

    @ParameterizedTest(name = "{0} -> expire : KO")
    @EnumSource(names = {"CANCELLED", "HONORED", "EXPIRED"})
    void a_finished_booking_cannot_expire(ArrivalStationBookingStatus status) {
        ArrivalStationBooking booking = ArrivalStationBookingMother.withStatus(status);

        assertThrows(IllegalStateException.class, () -> booking.expire());
        assertEquals(status, booking.status());
    }
}
