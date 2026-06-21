package com.aureon.domain.port.out;

import com.aureon.domain.model.Notification;

import java.util.List;
import java.util.UUID;

public interface NotificationRepository {

    List<Notification> findByUserId(UUID userId, boolean unreadOnly);

    Notification save(Notification notification);

    void markRead(UUID id, UUID userId);
}
