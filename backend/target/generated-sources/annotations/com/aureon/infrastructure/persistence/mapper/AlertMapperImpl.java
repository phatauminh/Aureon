package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.AlertDirection;
import com.aureon.domain.model.AlertStatus;
import com.aureon.domain.model.PriceAlert;
import com.aureon.infrastructure.persistence.entity.PriceAlertEntity;
import java.math.BigDecimal;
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
public class AlertMapperImpl implements AlertMapper {

    @Override
    public PriceAlert toDomain(PriceAlertEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        UUID userId = null;
        String symbol = null;
        BigDecimal thresholdPrice = null;
        String currency = null;
        AlertDirection direction = null;
        AlertStatus status = null;
        Instant createdAt = null;
        Instant triggeredAt = null;
        BigDecimal triggerPrice = null;

        id = entity.getId();
        userId = entity.getUserId();
        symbol = entity.getSymbol();
        thresholdPrice = entity.getThresholdPrice();
        currency = entity.getCurrency();
        direction = entity.getDirection();
        status = entity.getStatus();
        createdAt = entity.getCreatedAt();
        triggeredAt = entity.getTriggeredAt();
        triggerPrice = entity.getTriggerPrice();

        PriceAlert priceAlert = new PriceAlert( id, userId, symbol, thresholdPrice, currency, direction, status, createdAt, triggeredAt, triggerPrice );

        return priceAlert;
    }

    @Override
    public PriceAlertEntity toEntity(PriceAlert domain) {
        if ( domain == null ) {
            return null;
        }

        PriceAlertEntity priceAlertEntity = new PriceAlertEntity();

        priceAlertEntity.setId( domain.id() );
        priceAlertEntity.setUserId( domain.userId() );
        priceAlertEntity.setSymbol( domain.symbol() );
        priceAlertEntity.setThresholdPrice( domain.thresholdPrice() );
        priceAlertEntity.setCurrency( domain.currency() );
        priceAlertEntity.setDirection( domain.direction() );
        priceAlertEntity.setStatus( domain.status() );
        priceAlertEntity.setCreatedAt( domain.createdAt() );
        priceAlertEntity.setTriggeredAt( domain.triggeredAt() );
        priceAlertEntity.setTriggerPrice( domain.triggerPrice() );

        return priceAlertEntity;
    }
}
