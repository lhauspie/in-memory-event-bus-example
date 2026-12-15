package com.acme.shared.infrastructure.eventbus;

import com.acme.shared.domain.event.Event;

/**
 * Levée par {@link EventBus#publish} quand au moins un handler a échoué.
 * Tous les handlers ont malgré tout été exécutés ; chaque échec est ajouté en "suppressed".
 */
public class EventDispatchException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final transient Event event;

    public EventDispatchException(Event event) {
        super("At least one handler failed while dispatching " + event.type().name());
        this.event = event;
    }

    public Event event() {
        return event;
    }
}
