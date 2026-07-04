export interface GoldPrice {
  symbol: string;
  price: number;
  currency: string;
  source: string;
  recordedAt: string;
  changeAmount: number;
  changePercent: number;
  stale: boolean;
}

export type ChartRange = "1D" | "1W" | "1M" | "3M" | "1Y" | "5Y";

export interface OhlcvCandle {
  timestamp: string;
  open: number;
  high: number;
  low: number;
  close: number;
  volume: number;
}

export interface OhlcvResponse {
  symbol: string;
  range: ChartRange;
  candles: OhlcvCandle[];
  dataComplete: boolean;
}
