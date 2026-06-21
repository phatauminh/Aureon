package com.aureon.infrastructure.persistence.adapter;

import com.aureon.domain.model.Notification;
import com.aureon.domain.port.out.NotificationRepository;
import com.aureon.infrastructure.persistence.entity.NotificationEntity;
import com.aureon.infrastructure.persistence.mapper.NotificationMapper;
import com.aureon.infrastructure.persistence.repository.NotificationJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public class NotificationRepositoryAdapter implements NotificationRepository {

    private final NotificationJpaRepository jpa;
    private final NotificationMapper mapper;

    public NotificationRepositoryAdapter(NotificationJpaRepository jpa, NotificationMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public List<Notification> findByUserId(UUID userId, boolean unreadOnly) {
        var entities = unreadOnly
                ? jpa.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId)
                : jpa.findByUserIdOrderByCreatedAtDesc(userId);
        return entities.stream().map(mapper::toDomain).toList();
    }

    @Override
    public Notification save(Notification notification) {
        NotificationEntity entity = mapper.toEntity(notification);
        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        return mapper.toDomain(jpa.save(entity));
    }

    @Override
    @Transactional
    public void markRead(UUID id, UUID userId) {
        jpa.findById(id)
                .filter(n -> n.getUserId().equals(userId))
                .ifPresent(n -> {
                    n.setRead(true);
                    jpa.save(n);
                });
    }
}
