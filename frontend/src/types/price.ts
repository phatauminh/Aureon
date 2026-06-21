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
