import axios from "axios";
import { useEffect, useState } from "react";
import type { ChartRange, GoldPrice, OhlcvResponse } from "../types/price";

const api = axios.create({ baseURL: "/api/v1" });

export async function fetchLivePrice(symbol: string): Promise<GoldPrice> {
  const { data } = await api.get<GoldPrice>("/prices/live", { params: { symbol } });
  return data;
}

export async function fetchPriceHistory(
  symbol: string,
  range: ChartRange,
): Promise<OhlcvResponse> {
  const { data } = await api.get<OhlcvResponse>("/charts/history", {
    params: { symbol, range },
  });
  return data;
}

interface LivePriceStreamState {
  price: GoldPrice | null;
  error: boolean;
}

/**
 * Subscribes to the server-sent live price stream for a symbol. Falls back to
 * an error flag (consumed by the stale banner) when the stream drops.
 */
export function useLivePriceStream(symbol: string): LivePriceStreamState {
  const [price, setPrice] = useState<GoldPrice | null>(null);
  const [error, setError] = useState(false);

  useEffect(() => {
    const url = `/api/v1/prices/live/stream?symbol=${encodeURIComponent(symbol)}`;
    const source = new EventSource(url);

    source.addEventListener("price", (event) => {
      try {
        setPrice(JSON.parse((event as MessageEvent).data) as GoldPrice);
        setError(false);
      } catch {
        setError(true);
      }
    });

    source.addEventListener("unavailable", () => setError(true));
    source.onerror = () => setError(true);

    return () => source.close();
  }, [symbol]);

  return { price, error };
}
