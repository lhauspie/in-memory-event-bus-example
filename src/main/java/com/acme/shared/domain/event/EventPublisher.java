package com.acme.shared.domain.event;

/**
 * Côté émetteur du bus : c'est la seule dépendance dont a besoin un service qui publie.
 */
public interface EventPublisher {

    void publish(Event event);
}
