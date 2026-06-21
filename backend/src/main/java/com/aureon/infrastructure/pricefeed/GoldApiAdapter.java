package com.aureon.infrastructure.pricefeed;

import com.aureon.domain.exception.PriceFeedUnavailableException;
import com.aureon.domain.model.GoldPrice;
import com.aureon.domain.port.out.PriceFeedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;

/**
 * {@link PriceFeedPort} adapter backed by GoldAPI.io. The access token is
 * injected from configuration and sent via the {@code x-access-token} header;
 * it is never hardcoded or logged.
 */
@Component
public class GoldApiAdapter implements PriceFeedPort {

    private static final Logger log = LoggerFactory.getLogger(GoldApiAdapter.class);
    private static final String SOURCE = "goldapi.io";

    private final WebClient webClient;
    private final String apiKey;

    public GoldApiAdapter(
            WebClient.Builder webClientBuilder,
            @Value("${aureon.pricefeed.base-url}") String baseUrl,
            @Value("${aureon.pricefeed.api-key}") String apiKey) {
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
        this.apiKey = apiKey;
    }

    @Override
    public GoldPrice fetchLive(String symbol) {
        // GoldAPI path format: /{metal}/{currency} e.g. /XAU/USD
        String path = "/" + symbol;
        try {
            GoldApiResponse response = webClient.get()
                    .uri(path)
                    .header("x-access-token", apiKey)
                    .retrieve()
                    .bodyToMono(GoldApiResponse.class)
                    .timeout(Duration.ofSeconds(8))
                    .block();

            if (response == null || response.price() == null) {
                throw new PriceFeedUnavailableException(
                        "Empty price response for " + symbol);
            }

            String currency = response.currency() != null
                    ? response.currency()
                    : currencyFromSymbol(symbol);

            return new GoldPrice(
                    symbol,
                    BigDecimal.valueOf(response.price()),
                    currency,
                    SOURCE,
                    response.timestamp() > 0
                            ? Instant.ofEpochSecond(response.timestamp())
                            : Instant.now(),
                    response.ch() != null ? BigDecimal.valueOf(response.ch()) : null,
                    response.chp() != null ? BigDecimal.valueOf(response.chp()) : null);
        } catch (WebClientResponseException e) {
            log.warn("GoldAPI returned {} for {}", e.getStatusCode(), symbol);
            throw new PriceFeedUnavailableException(
                    "Price feed error for " + symbol, e);
        } catch (PriceFeedUnavailableException e) {
            throw e;
        } catch (Exception e) {
            log.warn("Failed to reach price feed for {}: {}", symbol, e.getMessage());
            throw new PriceFeedUnavailableException(
                    "Price feed unreachable for " + symbol, e);
        }
    }

    private String currencyFromSymbol(String symbol) {
        int slash = symbol.indexOf('/');
        return slash >= 0 ? symbol.substring(slash + 1) : "USD";
    }
}
