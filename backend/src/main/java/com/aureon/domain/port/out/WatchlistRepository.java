package com.aureon.domain.port.out;

import com.aureon.domain.model.WatchlistItem;

import java.util.List;
import java.util.UUID;

public interface WatchlistRepository {

    List<WatchlistItem> findByUserId(UUID userId);

    WatchlistItem save(WatchlistItem item);

    void deleteByUserIdAndSymbol(UUID userId, String symbol);

    boolean existsByUserIdAndSymbol(UUID userId, String symbol);
}
