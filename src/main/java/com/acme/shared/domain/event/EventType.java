package com.acme.shared.domain.event;

import java.util.Objects;

/**
 * Identifie un type d'événement. Sert de clé de routage dans le bus.
 */
public record EventType<E extends Event>(Class<E> eventClass) {

    public EventType {
        Objects.requireNonNull(eventClass, "eventClass");
    }

    public static <E extends Event> EventType<E> of(Class<E> eventClass) {
        return new EventType<>(eventClass);
    }

    public String name() {
        return eventClass.getSimpleName();
    }

    @Override
    public String toString() {
        return name();
    }
}
