import { http, HttpResponse } from "msw";

const livePrice = (symbol: string) => ({
  symbol,
  price: symbol === "XAU/USD" ? 2345.67 : 73250000,
  currency: symbol === "XAU/USD" ? "USD" : "VND",
  source: "goldapi.io",
  recordedAt: new Date().toISOString(),
  changeAmount: 12.34,
  changePercent: 0.53,
  stale: false,
});

export const handlers = [
  // Prices
  http.get("/api/v1/prices/live", ({ request }) => {
    const url = new URL(request.url);
    const symbol = url.searchParams.get("symbol") ?? "XAU/USD";
    return HttpResponse.json(livePrice(symbol));
  }),

  // Charts
  http.get("/api/v1/charts/history", () =>
    HttpResponse.json({ symbol: "XAU/USD", range: "1M", dataComplete: true, candles: [] })
  ),
  http.get("/api/v1/charts/indicators", () =>
    HttpResponse.json({ symbol: "XAU/USD", range: "1M", indicators: {} })
  ),

  // Chat
  http.post("/api/v1/chat/message", () =>
    HttpResponse.text("Gold has trended upward over the last 30 days.")
  ),
  http.get("/api/v1/chat/history", () => HttpResponse.json({ sessionId: "mock", messages: [] })),

  // Auth
  http.get("/api/v1/auth/me", () => new HttpResponse(null, { status: 401 })),

  // Watchlist
  http.get("/api/v1/watchlist", () => HttpResponse.json({ items: [] })),

  // Portfolio
  http.get("/api/v1/portfolio/holdings", () => HttpResponse.json({ holdings: [] })),

  // Alerts
  http.get("/api/v1/alerts", () => HttpResponse.json({ alerts: [] })),
];
