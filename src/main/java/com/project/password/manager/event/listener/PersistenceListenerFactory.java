package com.project.password.manager.event.listener;

import org.jetbrains.annotations.NotNull;

import com.project.password.manager.event.EventType;
import com.project.password.manager.model.IEntity;
import com.project.password.manager.event.EntityEventFactory;
import com.project.password.manager.event.EntityChangeDetector;
import com.project.password.manager.event.EntitySnapshotter;
import com.project.password.manager.util.ModelObjectMapperFactory;
import com.project.password.manager.logging.IEventLogger;
import com.project.password.manager.logging.Log4jEventLogger;

/** Creates persistence listeners wired to the application event listeners. */
public class PersistenceListenerFactory {

    private final IPersistenceListenerSubscriberManager subscriberManager;
    private final EntitySnapshotter snapshotter;
    private final EntityEventFactory eventFactory;
    private final IEventLogger eventLogger;

    public PersistenceListenerFactory(@NotNull IEventListenerProvider listenerProvider) {
        this(new PersistenceListenerSubscriberManager(),
                new EntitySnapshotter(ModelObjectMapperFactory.create()),
                new EntityEventFactory(EntityChangeDetector.getDefault()), new Log4jEventLogger());
    }

    public PersistenceListenerFactory(@NotNull IEventListenerProvider listenerProvider,
            @NotNull IPersistenceListenerSubscriberManager subscriberManager,
            @NotNull EntitySnapshotter snapshotter, @NotNull EntityEventFactory eventFactory) {
        this(subscriberManager, snapshotter, eventFactory, new Log4jEventLogger());
    }

    public PersistenceListenerFactory(
            @NotNull IPersistenceListenerSubscriberManager subscriberManager,
            @NotNull EntitySnapshotter snapshotter, @NotNull EntityEventFactory eventFactory,
            @NotNull IEventLogger eventLogger) {
        this.subscriberManager = subscriberManager;
        this.snapshotter = snapshotter;
        this.eventFactory = eventFactory;
        this.eventLogger = eventLogger;
    }

    @NotNull
    public <T extends IEntity> IPersistenceEventListener<T> create(@NotNull T entity, @NotNull EventType type) {
        PersistenceListener<T> listener = new PersistenceListener<>(entity, type, snapshotter, eventFactory,
                subscriberManager, eventLogger);
        return listener;
    }
}
