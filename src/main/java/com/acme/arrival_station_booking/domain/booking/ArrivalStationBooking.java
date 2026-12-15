package com.acme.arrival_station_booking.domain.booking;

import com.acme.arrival_station_booking.domain.station.StationId;

import java.util.Objects;

import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.CANCELLED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.CONFIRMED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.EXPIRED;
import static com.acme.arrival_station_booking.domain.booking.ArrivalStationBookingStatus.HONORED;

/**
 * Agrégat ArrivalStationBooking : la réservation, par un utilisateur, d'un créneau dans une station d'arrivée.
 * Référence la station par son identité ({@link StationId}), jamais par l'objet {@code Station}.
 *
 * <p>Invariant : une réservation naît {@link ArrivalStationBookingStatus#CONFIRMED CONFIRMED} et n'en sort
 * qu'une seule fois, vers {@code CANCELLED}, {@code HONORED} ou {@code EXPIRED}, qui sont terminaux.
 */
public final class ArrivalStationBooking {

    private final ArrivalStationBookingId id;
    private final UserId owner;
    private final StationId arrivalStation;
    private ArrivalStationBookingStatus status;

    public ArrivalStationBooking(ArrivalStationBookingId id, UserId owner, StationId arrivalStation) {
        this.id = Objects.requireNonNull(id, "id");
        this.owner = Objects.requireNonNull(owner, "owner");
        this.arrivalStation = Objects.requireNonNull(arrivalStation, "arrivalStation");
        this.status = CONFIRMED;
    }

    public ArrivalStationBookingId id() {
        return id;
    }

    public UserId owner() {
        return owner;
    }

    public StationId arrivalStation() {
        return arrivalStation;
    }

    public ArrivalStationBookingStatus status() {
        return status;
    }

    /**
     * Annulation par l'utilisateur : CONFIRMED → CANCELLED.
     *
     * @return l'événement {@link ArrivalStationBookingCancelled} à publier
     * @throws IllegalArgumentException si {@code userId} n'est pas le propriétaire de la réservation
     * @throws IllegalStateException    si la réservation n'est pas CONFIRMED
     */
    public ArrivalStationBookingCancelled cancel(UserId userId) {
        Objects.requireNonNull(userId, "userId");
        if (!owner.equals(userId)) {
            throw new IllegalArgumentException(
                    "User " + userId.value() + " does not own booking " + id.value());
        }
        status = status.transitionTo(CANCELLED);

        return new ArrivalStationBookingCancelled(userId, id, arrivalStation);
    }

    /**
     * L'utilisateur a déposé son vélo dans la station réservée : CONFIRMED → HONORED.
     *
     * @throws IllegalStateException si la réservation n'est pas CONFIRMED
     */
    public void honor() {
        status = status.transitionTo(HONORED);
    }

    /**
     * La réservation n'a pas été utilisée à temps : CONFIRMED → EXPIRED.
     *
     * @throws IllegalStateException si la réservation n'est pas CONFIRMED
     */
    public void expire() {
        status = status.transitionTo(EXPIRED);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ArrivalStationBooking other && id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "ArrivalStationBooking[id=" + id.value() + ", owner=" + owner.value()
                + ", arrivalStation=" + arrivalStation.value() + ", status=" + status + "]";
    }
}
