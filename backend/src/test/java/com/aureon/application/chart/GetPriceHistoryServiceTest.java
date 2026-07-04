package com.aureon.application.chart;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.aureon.domain.model.ChartRange;
import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.model.PriceHistory;
import com.aureon.domain.port.out.GoldPriceRepository;

@ExtendWith(MockitoExtension.class)
class GetPriceHistoryServiceTest {

    @Mock
    GoldPriceRepository repository;

    @InjectMocks
    GetPriceHistoryService service;

    private GoldPrice price(Instant at, String value) {
        return new GoldPrice("XAU/USD", new BigDecimal(value), "USD", "goldapi.io", at, null, null);
    }

    @Test
    void aggregatesPricesWithinSameBucketIntoOneCandle() {
        Instant now = Instant.now();
        // Three prices within the same hour -> one 1D (hourly) candle.
        Instant base = now.minus(2, ChronoUnit.HOURS);
        List<GoldPrice> prices = List.of(
                price(base, "2000.00"),
                price(base.plusSeconds(600), "2050.00"),
                price(base.plusSeconds(1200), "1990.00"));

        when(repository.findBySymbolBetween(eq("XAU/USD"), any(), any())).thenReturn(prices);
        when(repository.findEarliestBySymbol("XAU/USD")).thenReturn(Optional.of(prices.get(0)));

        PriceHistory history = service.getHistory("XAU/USD", ChartRange.ONE_DAY);

        assertThat(history.symbol()).isEqualTo("XAU/USD");
        assertThat(history.range()).isEqualTo("1D");
        assertThat(history.candles()).hasSize(1);
        var candle = history.candles().get(0);
        assertThat(candle.open()).isEqualByComparingTo("2000.00");
        assertThat(candle.high()).isEqualByComparingTo("2050.00");
        assertThat(candle.low()).isEqualByComparingTo("1990.00");
        assertThat(candle.close()).isEqualByComparingTo("1990.00");
        assertThat(candle.volume()).isEqualByComparingTo("0");
    }

    @Test
    void flagsDataIncompleteWhenHistoryStartsAfterRangeBegan() {
        Instant now = Instant.now();
        List<GoldPrice> prices = List.of(price(now.minus(1, ChronoUnit.HOURS), "2100.00"));

        when(repository.findBySymbolBetween(eq("XAU/USD"), any(), any())).thenReturn(prices);
        // Earliest stored record is only 1h old but range is 1Y -> incomplete.
        when(repository.findEarliestBySymbol("XAU/USD"))
                .thenReturn(Optional.of(price(now.minus(1, ChronoUnit.HOURS), "2100.00")));

        PriceHistory history = service.getHistory("XAU/USD", ChartRange.ONE_YEAR);

        assertThat(history.dataComplete()).isFalse();
    }

    @Test
    void returnsEmptyIncompleteHistoryWhenNoDataStored() {
        when(repository.findBySymbolBetween(eq("XAU/USD"), any(), any())).thenReturn(List.of());
        when(repository.findEarliestBySymbol("XAU/USD")).thenReturn(Optional.empty());

        PriceHistory history = service.getHistory("XAU/USD", ChartRange.ONE_MONTH);

        assertThat(history.candles()).isEmpty();
        assertThat(history.dataComplete()).isFalse();
    }
}
