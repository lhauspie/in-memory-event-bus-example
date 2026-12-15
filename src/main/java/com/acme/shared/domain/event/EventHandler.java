package com.acme.shared.domain.event;

/**
 * Code exécuté à la réception d'un événement. Interface fonctionnelle : une lambda suffit.
 */
@FunctionalInterface
public interface EventHandler<E extends Event> {

    void handle(E event);
}
