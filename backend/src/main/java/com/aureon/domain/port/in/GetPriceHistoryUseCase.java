package com.aureon.domain.port.in;

import com.aureon.domain.model.ChartRange;
import com.aureon.domain.model.PriceHistory;

public interface GetPriceHistoryUseCase {

    PriceHistory getHistory(String symbol, ChartRange range);
}
