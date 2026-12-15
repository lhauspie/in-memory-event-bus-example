package com.acme.shared.domain.event;

/**
 * Marqueur de tous les événements métier transportés par le bus.
 * Un événement est un fait passé et immuable : on l'implémente idéalement avec un {@code record}.
 */
public interface Event {

    default EventType<? extends Event> type() {
        return EventType.of(getClass());
    }
}
