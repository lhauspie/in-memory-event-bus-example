package com.acme.shared.domain.event;

/**
 * Côté récepteur du bus : c'est la seule dépendance dont a besoin un event handler.
 */
public interface EventSubscriber {

    /**
     * Abonne {@code handler} aux événements de type {@code eventClass}.
     */
    <E extends Event> void subscribe(Class<E> eventClass, EventHandler<? super E> handler);
}
