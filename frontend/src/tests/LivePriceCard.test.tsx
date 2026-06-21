import { render, screen } from "@testing-library/react";
import { describe, it, expect } from "vitest";
import LivePriceCard from "../components/dashboard/LivePriceCard";
import DataStaleBanner from "../components/dashboard/DataStaleBanner";
import type { GoldPrice } from "../types/price";

const basePrice: GoldPrice = {
  symbol: "XAU/USD",
  price: 2345.67,
  currency: "USD",
  source: "goldapi.io",
  recordedAt: "2026-06-20T12:00:00Z",
  changeAmount: 12.34,
  changePercent: 0.53,
  stale: false,
};

describe("LivePriceCard", () => {
  it("renders the symbol and price", () => {
    render(<LivePriceCard data={basePrice} />);
    expect(screen.getByText("XAU/USD")).toBeInTheDocument();
    expect(screen.getByText(/2,345.67/)).toBeInTheDocument();
  });

  it("renders the change badge with percentage", () => {
    render(<LivePriceCard data={basePrice} />);
    expect(screen.getByText(/0.53%/)).toBeInTheDocument();
  });

  it("shows the stale banner when stale", () => {
    render(<DataStaleBanner lastUpdated={basePrice.recordedAt} />);
    expect(screen.getByRole("alert")).toHaveTextContent(/unavailable/i);
  });
});
