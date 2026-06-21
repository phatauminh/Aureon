package com.aureon.application.price;

import com.aureon.domain.exception.PriceFeedUnavailableException;
import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.model.LivePriceSnapshot;
import com.aureon.domain.port.out.GoldPriceRepository;
import com.aureon.domain.port.out.PriceCachePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetLivePriceServiceTest {

    @Mock
    PriceCachePort cache;

    @Mock
    GoldPriceRepository repository;

    @InjectMocks
    GetLivePriceService service;

    @Test
    void usesFeedProvidedChangeWhenPresent() {
        Instant now = Instant.now();
        GoldPrice current = new GoldPrice("XAU/USD", new BigDecimal("2100.00"), "USD", "goldapi.io",
                now, new BigDecimal("12.34"), new BigDecimal("0.53"));

        when(cache.getLivePrice("XAU/USD")).thenReturn(Optional.of(current));

        LivePriceSnapshot result = service.getLivePrice("XAU/USD");

        assertThat(result.stale()).isFalse();
        assertThat(result.changeAmount()).isEqualByComparingTo("12.34");
        assertThat(result.changePercent()).isEqualByComparingTo("0.53");
        // Feed change is authoritative; no DB lookback query is performed.
        verifyNoInteractions(repository);
    }

    @Test
    void computesChangeAgainst24hCloseWhenFeedChangeAbsent() {
        Instant now = Instant.now();
        GoldPrice current = new GoldPrice("XAU/USD", new BigDecimal("2100.00"), "USD", "goldapi.io", now, null, null);
        GoldPrice dayAgo = new GoldPrice("XAU/USD", new BigDecimal("2000.00"), "USD", "goldapi.io",
                now.minus(24, ChronoUnit.HOURS), null, null);

        when(cache.getLivePrice("XAU/USD")).thenReturn(Optional.of(current));
        when(repository.findLatestBySymbolBefore(eq("XAU/USD"), any())).thenReturn(Optional.of(dayAgo));

        LivePriceSnapshot result = service.getLivePrice("XAU/USD");

        assertThat(result.stale()).isFalse();
        assertThat(result.changeAmount()).isEqualByComparingTo("100.00");
        assertThat(result.changePercent()).isEqualByComparingTo("5.0000");
    }

    @Test
    void fallsBackToRepositoryAndFlagsStaleOnCacheMiss() {
        Instant now = Instant.now();
        GoldPrice stored = new GoldPrice("XAU/USD", new BigDecimal("2100.00"), "USD", "goldapi.io", now, null, null);

        when(cache.getLivePrice("XAU/USD")).thenReturn(Optional.empty());
        when(repository.findLatestBySymbol("XAU/USD")).thenReturn(Optional.of(stored));
        when(repository.findLatestBySymbolBefore(eq("XAU/USD"), any())).thenReturn(Optional.empty());

        LivePriceSnapshot result = service.getLivePrice("XAU/USD");

        assertThat(result.stale()).isTrue();
        assertThat(result.changeAmount()).isEqualByComparingTo("0");
        assertThat(result.changePercent()).isEqualByComparingTo("0");
    }

    @Test
    void throwsWhenNoDataAvailable() {
        when(cache.getLivePrice("XAU/USD")).thenReturn(Optional.empty());
        when(repository.findLatestBySymbol("XAU/USD")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getLivePrice("XAU/USD"))
                .isInstanceOf(PriceFeedUnavailableException.class);
    }
}
