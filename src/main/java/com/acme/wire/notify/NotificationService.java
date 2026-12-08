package com.acme.wire.notify;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class NotificationService {

    private final Map<String, Notification> store = new ConcurrentHashMap<>();

    @Inject
    PayloadBuilder payloadBuilder;

    public Notification send(Notification notification) {
        payloadBuilder.buildPayload(notification);
        notification.setStatus(Notification.Status.SENT);
        store.put(notification.getId(), notification);
        return notification;
    }

    public List<Notification> list() {
        return Collections.unmodifiableList(new ArrayList<>(store.values()));
    }

    public Notification getById(String id) {
        return store.get(id);
    }
}
