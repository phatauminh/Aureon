package com.aureon.infrastructure.pricefeed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Subset of the GoldAPI.io live price response.
 * See https://www.goldapi.io/ for the full schema.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record GoldApiResponse(
        long timestamp,
        String metal,
        String currency,
        Double price,
        @JsonProperty("prev_close_price") Double prevClosePrice,
        Double ch,
        Double chp
) {
}
