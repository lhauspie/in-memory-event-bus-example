package com.acme.arrival_station_booking.domain.booking;

/**
 * Cycle de vie d'une réservation de station d'arrivée.
 * Seul {@link #CONFIRMED} admet une transition : les trois autres statuts sont terminaux.
 */
public enum ArrivalStationBookingStatus {
    /** Le créneau est réservé dans la station d'arrivée. */
    CONFIRMED,
    /** L'utilisateur a annulé sa réservation. */
    CANCELLED,
    /** L'utilisateur a déposé son vélo dans la station réservée. */
    HONORED,
    /** La réservation n'a pas été utilisée à temps. */
    EXPIRED;

    /**
     * Renvoie le statut {@code target} si la transition depuis ce statut est autorisée.
     *
     * @throws IllegalStateException si la transition est interdite
     */
    public ArrivalStationBookingStatus transitionTo(ArrivalStationBookingStatus target) {
        if (!canTransitionTo(target)) {
            throw new IllegalStateException("Cannot go from " + this + " to " + target);
        }
        return target;
    }

    private boolean canTransitionTo(ArrivalStationBookingStatus target) {
        return this == CONFIRMED && target != CONFIRMED;
    }
}
