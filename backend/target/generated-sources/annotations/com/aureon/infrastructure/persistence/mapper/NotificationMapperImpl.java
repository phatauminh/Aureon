package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.Notification;
import com.aureon.domain.model.NotificationType;
import com.aureon.infrastructure.persistence.entity.NotificationEntity;
import java.time.Instant;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-21T13:33:43+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public Notification toDomain(NotificationEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        UUID userId = null;
        NotificationType type = null;
        UUID referenceId = null;
        String title = null;
        String body = null;
        boolean read = false;
        Instant createdAt = null;

        id = entity.getId();
        userId = entity.getUserId();
        type = entity.getType();
        referenceId = entity.getReferenceId();
        title = entity.getTitle();
        body = entity.getBody();
        read = entity.isRead();
        createdAt = entity.getCreatedAt();

        Notification notification = new Notification( id, userId, type, referenceId, title, body, read, createdAt );

        return notification;
    }

    @Override
    public NotificationEntity toEntity(Notification domain) {
        if ( domain == null ) {
            return null;
        }

        NotificationEntity notificationEntity = new NotificationEntity();

        notificationEntity.setId( domain.id() );
        notificationEntity.setUserId( domain.userId() );
        notificationEntity.setType( domain.type() );
        notificationEntity.setReferenceId( domain.referenceId() );
        notificationEntity.setTitle( domain.title() );
        notificationEntity.setBody( domain.body() );
        notificationEntity.setRead( domain.read() );
        notificationEntity.setCreatedAt( domain.createdAt() );

        return notificationEntity;
    }
}
