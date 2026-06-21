package com.aureon.domain.port.in;

import com.aureon.domain.model.LivePriceSnapshot;

public interface GetLivePriceUseCase {

    LivePriceSnapshot getLivePrice(String symbol);
}
