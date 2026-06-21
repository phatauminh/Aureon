package com.aureon.infrastructure.persistence.mapper;

import com.aureon.domain.model.Holding;
import com.aureon.infrastructure.persistence.entity.HoldingEntity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-21T13:33:43+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.3 (Eclipse Adoptium)"
)
@Component
public class HoldingMapperImpl implements HoldingMapper {

    @Override
    public Holding toDomain(HoldingEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        UUID userId = null;
        String symbol = null;
        BigDecimal quantity = null;
        BigDecimal purchasePrice = null;
        String purchaseCurrency = null;
        LocalDate purchaseDate = null;
        String notes = null;

        id = entity.getId();
        userId = entity.getUserId();
        symbol = entity.getSymbol();
        quantity = entity.getQuantity();
        purchasePrice = entity.getPurchasePrice();
        purchaseCurrency = entity.getPurchaseCurrency();
        purchaseDate = entity.getPurchaseDate();
        notes = entity.getNotes();

        Holding holding = new Holding( id, userId, symbol, quantity, purchasePrice, purchaseCurrency, purchaseDate, notes );

        return holding;
    }

    @Override
    public HoldingEntity toEntity(Holding domain) {
        if ( domain == null ) {
            return null;
        }

        HoldingEntity holdingEntity = new HoldingEntity();

        holdingEntity.setId( domain.id() );
        holdingEntity.setUserId( domain.userId() );
        holdingEntity.setSymbol( domain.symbol() );
        holdingEntity.setQuantity( domain.quantity() );
        holdingEntity.setPurchasePrice( domain.purchasePrice() );
        holdingEntity.setPurchaseCurrency( domain.purchaseCurrency() );
        holdingEntity.setPurchaseDate( domain.purchaseDate() );
        holdingEntity.setNotes( domain.notes() );

        return holdingEntity;
    }
}
