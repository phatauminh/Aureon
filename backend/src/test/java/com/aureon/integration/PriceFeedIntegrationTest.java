package com.aureon.integration;

import com.aureon.domain.port.out.GoldPriceRepository;
import com.aureon.domain.port.out.PriceCachePort;
import com.aureon.infrastructure.scheduler.PricePollingScheduler;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import static com.github.tomakehurst.wiremock.client.WireMock.get;
import static com.github.tomakehurst.wiremock.client.WireMock.okJson;
import static com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration test (T047): spins up Postgres + Redis via Testcontainers and a
 * WireMock-stubbed GoldAPI feed, then asserts the polling scheduler writes the
 * fetched price to both the cache and the time-series store. Also exercises the
 * Flyway migrations and Hibernate schema validation on a real Postgres.
 */
@SpringBootTest
@Testcontainers
class PriceFeedIntegrationTest {

    @Container
    static final PostgreSQLContainer<?> POSTGRES =
            new PostgreSQLContainer<>(DockerImageName.parse("postgres:16"));

    @Container
    static final GenericContainer<?> REDIS =
            new GenericContainer<>(DockerImageName.parse("redis:7-alpine")).withExposedPorts(6379);

    static WireMockServer wireMock;

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        wireMock = new WireMockServer(options().dynamicPort());
        wireMock.start();
        stubSymbol("XAU/USD", "USD", 2345.67, 2333.00);
        stubSymbol("XAU/VND", "VND", 73250000, 73000000);

        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.data.redis.host", REDIS::getHost);
        registry.add("spring.data.redis.port", () -> REDIS.getMappedPort(6379));

        registry.add("aureon.pricefeed.base-url", wireMock::baseUrl);
        registry.add("aureon.pricefeed.api-key", () -> "test-key");

        // Dummy secrets so security / AI auto-config can initialise
        registry.add("spring.security.oauth2.client.registration.google.client-id", () -> "test-client");
        registry.add("spring.security.oauth2.client.registration.google.client-secret", () -> "test-secret");
        registry.add("spring.ai.openai.api-key", () -> "test-openai-key");
        registry.add("aureon.jwt.secret", () -> "test-jwt-secret-that-is-at-least-32-chars-long");
    }

    private static void stubSymbol(String symbol, String currency, double price, double prevClose) {
        wireMock.stubFor(get(urlPathEqualTo("/" + symbol))
                .willReturn(okJson("""
                        {
                          "timestamp": 1718900000,
                          "metal": "XAU",
                          "currency": "%s",
                          "price": %s,
                          "prev_close_price": %s,
                          "ch": %s,
                          "chp": 0.53
                        }
                        """.formatted(currency, price, prevClose, price - prevClose))));
    }

    @AfterAll
    static void tearDown() {
        if (wireMock != null) {
            wireMock.stop();
        }
    }

    @Autowired
    PricePollingScheduler scheduler;

    @Autowired
    PriceCachePort cache;

    @Autowired
    GoldPriceRepository repository;

    @Test
    void pollWritesPriceToCacheAndDatabase() {
        scheduler.pollPrices();

        assertThat(cache.getLivePrice("XAU/USD"))
                .isPresent()
                .get()
                .satisfies(p -> assertThat(p.price().doubleValue()).isEqualTo(2345.67));

        assertThat(repository.findLatestBySymbol("XAU/USD"))
                .isPresent()
                .get()
                .satisfies(p -> assertThat(p.currency()).isEqualTo("USD"));
    }
}
