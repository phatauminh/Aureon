package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.GoldPrice;
import com.aureon.infrastructure.persistence.entity.GoldPriceEntity;
import java.math.BigDecimal;
import java.time.Instant;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-21T13:33:43+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class GoldPriceMapperImpl implements GoldPriceMapper {

    @Override
    public GoldPrice toDomain(GoldPriceEntity entity) {
        if ( entity == null ) {
            return null;
        }

        String symbol = null;
        BigDecimal price = null;
        String currency = null;
        String source = null;
        Instant recordedAt = null;

        symbol = entity.getSymbol();
        price = entity.getPrice();
        currency = entity.getCurrency();
        source = entity.getSource();
        recordedAt = entity.getRecordedAt();

        BigDecimal changeAmount = null;
        BigDecimal changePercent = null;

        GoldPrice goldPrice = new GoldPrice( symbol, price, currency, source, recordedAt, changeAmount, changePercent );

        return goldPrice;
    }

    @Override
    public GoldPriceEntity toEntity(GoldPrice domain) {
        if ( domain == null ) {
            return null;
        }

        GoldPriceEntity goldPriceEntity = new GoldPriceEntity();

        goldPriceEntity.setSymbol( domain.symbol() );
        goldPriceEntity.setPrice( domain.price() );
        goldPriceEntity.setCurrency( domain.currency() );
        goldPriceEntity.setSource( domain.source() );

        return goldPriceEntity;
    }
}
