package com.acme.shared.infrastructure.eventbus;

import com.acme.shared.domain.event.Event;
import com.acme.shared.domain.event.EventHandler;
import com.acme.shared.domain.event.EventPublisher;
import com.acme.shared.domain.event.EventSubscriber;
import com.acme.shared.domain.event.EventType;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Adapter d'infrastructure : implémentation in-memory, synchrone et thread-safe
 * des ports {@link EventPublisher} et {@link EventSubscriber}.
 *
 * <ul>
 *   <li>Routage sur le type exact de l'événement ({@link Event#type()}).</li>
 *   <li>Les handlers sont exécutés dans le thread de l'appelant de {@link #publish}, dans l'ordre d'abonnement.</li>
 *   <li>Un handler en échec n'empêche pas les suivants de s'exécuter ; les erreurs sont remontées
 *       ensemble via une {@link EventDispatchException}.</li>
 *   <li>Un handler peut lui-même publier ou s'abonner pendant un dispatch.</li>
 * </ul>
 */
public final class EventBus implements EventPublisher, EventSubscriber {

    private final Map<EventType<?>, List<EventHandler<? super Event>>> handlersByType = new ConcurrentHashMap<>();

    @Override
    public <E extends Event> void subscribe(Class<E> eventClass, EventHandler<? super E> handler) {
        Objects.requireNonNull(eventClass, "eventClass");
        Objects.requireNonNull(handler, "handler");

        @SuppressWarnings("unchecked")
        EventHandler<? super Event> registered = (EventHandler<? super Event>) handler;

        handlersByType
                .computeIfAbsent(EventType.of(eventClass), type -> new CopyOnWriteArrayList<>())
                .add(registered);
    }

    @Override
    public void publish(Event event) {
        Objects.requireNonNull(event, "event");

        List<EventHandler<? super Event>> handlers = handlersByType.getOrDefault(event.type(), List.of());

        EventDispatchException failure = null;
        for (EventHandler<? super Event> handler : handlers) {
            try {
                handler.handle(event);
            } catch (RuntimeException e) {
                if (failure == null) {
                    failure = new EventDispatchException(event);
                }
                failure.addSuppressed(e);
            }
        }
        if (failure != null) {
            throw failure;
        }
    }
}
