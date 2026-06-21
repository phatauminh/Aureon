package com.aureon.presentation.rest;

import com.aureon.domain.exception.PriceFeedUnavailableException;
import com.aureon.domain.model.LivePriceSnapshot;
import com.aureon.domain.port.in.GetLivePriceUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientAutoConfiguration;
import org.springframework.boot.autoconfigure.security.oauth2.client.servlet.OAuth2ClientWebSecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Contract test for GET /api/v1/prices/live (per contracts/prices.yaml).
 * Security filters are disabled so the slice focuses on the controller contract.
 */
@WebMvcTest(controllers = PriceController.class,
        excludeAutoConfiguration = {OAuth2ClientAutoConfiguration.class, OAuth2ClientWebSecurityAutoConfiguration.class},
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                pattern = "com\\.aureon\\.infrastructure\\..*"))
@AutoConfigureMockMvc(addFilters = false)
class PricesContractTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    GetLivePriceUseCase getLivePrice;

    @Test
    void returnsLivePriceWithRequiredSchema() throws Exception {
        when(getLivePrice.getLivePrice(eq("XAU/USD"))).thenReturn(new LivePriceSnapshot(
                "XAU/USD", new BigDecimal("2345.67"), "USD", "goldapi.io",
                Instant.parse("2026-06-20T12:00:00Z"),
                new BigDecimal("12.34"), new BigDecimal("0.53"), false));

        mockMvc.perform(get("/api/v1/prices/live").param("symbol", "XAU/USD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.symbol").value("XAU/USD"))
                .andExpect(jsonPath("$.price").value(2345.67))
                .andExpect(jsonPath("$.currency").value("USD"))
                .andExpect(jsonPath("$.source").value("goldapi.io"))
                .andExpect(jsonPath("$.changeAmount").value(12.34))
                .andExpect(jsonPath("$.changePercent").value(0.53))
                .andExpect(jsonPath("$.recordedAt").exists());
    }

    @Test
    void returns503SchemaWhenFeedUnavailable() throws Exception {
        when(getLivePrice.getLivePrice(eq("XAU/USD")))
                .thenThrow(new PriceFeedUnavailableException("no data"));

        mockMvc.perform(get("/api/v1/prices/live").param("symbol", "XAU/USD"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.code").value("PRICE_FEED_UNAVAILABLE"))
                .andExpect(jsonPath("$.message").exists());
    }
}
