package com.aureon.domain.port.out;

import com.aureon.domain.model.GoldPrice;

public interface PriceFeedPort {

    GoldPrice fetchLive(String symbol);
}
