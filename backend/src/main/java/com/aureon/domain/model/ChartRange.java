package com.aureon.domain.model;

import java.time.Duration;

/**
 * Supported chart time ranges. Each range defines how far back to look
 * ({@code lookback}) and the bucket size used to aggregate stored point-in-time
 * prices into OHLCV candles ({@code bucket}).
 */
public enum ChartRange {
    ONE_DAY("1D", Duration.ofDays(1), Duration.ofHours(1)),
    ONE_WEEK("1W", Duration.ofDays(7), Duration.ofHours(6)),
    ONE_MONTH("1M", Duration.ofDays(30), Duration.ofDays(1)),
    THREE_MONTHS("3M", Duration.ofDays(90), Duration.ofDays(1)),
    ONE_YEAR("1Y", Duration.ofDays(365), Duration.ofDays(7)),
    FIVE_YEARS("5Y", Duration.ofDays(1825), Duration.ofDays(30));

    private final String code;
    private final Duration lookback;
    private final Duration bucket;

    ChartRange(String code, Duration lookback, Duration bucket) {
        this.code = code;
        this.lookback = lookback;
        this.bucket = bucket;
    }

    public String code() {
        return code;
    }

    public Duration lookback() {
        return lookback;
    }

    public Duration bucket() {
        return bucket;
    }

    /**
     * Resolves a range from its API code (e.g. {@code "1D"}), case-insensitively.
     *
     * @throws IllegalArgumentException when the code is not one of the supported ranges
     */
    public static ChartRange fromCode(String code) {
        for (ChartRange range : values()) {
            if (range.code.equalsIgnoreCase(code)) {
                return range;
            }
        }
        throw new IllegalArgumentException(
                "Invalid range '" + code + "'. Allowed values: 1D, 1W, 1M, 3M, 1Y, 5Y");
    }
}
