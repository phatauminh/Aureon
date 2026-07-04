import { useEffect, useState } from "react";
import {
  Area,
  AreaChart,
  CartesianGrid,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis,
} from "recharts";
import { fetchPriceHistory } from "../../api/pricesApi";
import type { ChartRange, OhlcvResponse } from "../../types/price";

const RANGES: ChartRange[] = ["1D", "1W", "1M", "3M", "1Y", "5Y"];

interface PriceTrendChartProps {
  symbol: string;
}

interface ChartPoint {
  time: string;
  close: number;
}

/**
 * Historical price trend chart for a symbol. Fetches OHLCV candles from
 * /charts/history and renders the close price as an area line. The selected
 * range can be switched via the buttons above the chart.
 */
export default function PriceTrendChart({ symbol }: PriceTrendChartProps) {
  const [range, setRange] = useState<ChartRange>("1W");
  const [data, setData] = useState<OhlcvResponse | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(false);

  useEffect(() => {
    let cancelled = false;
    setLoading(true);
    setError(false);
    fetchPriceHistory(symbol, range)
      .then((res) => {
        if (!cancelled) setData(res);
      })
      .catch(() => {
        if (!cancelled) setError(true);
      })
      .finally(() => {
        if (!cancelled) setLoading(false);
      });
    return () => {
      cancelled = true;
    };
  }, [symbol, range]);

  const points: ChartPoint[] =
    data?.candles.map((c) => ({
      time: new Date(c.timestamp).toLocaleString(undefined, {
        month: "short",
        day: "numeric",
        hour: range === "1D" ? "2-digit" : undefined,
      }),
      close: c.close,
    })) ?? [];

  const positive =
    points.length >= 2 && points[points.length - 1].close >= points[0].close;
  const stroke = positive ? "#22c55e" : "#ef4444";

  return (
    <div className="rounded-xl border border-slate-700 bg-slate-800/50 p-5 shadow">
      <div className="mb-4 flex items-center justify-between">
        <h2 className="text-lg font-semibold text-slate-100">{symbol} · Trend</h2>
        <div className="flex gap-1">
          {RANGES.map((r) => (
            <button
              key={r}
              type="button"
              onClick={() => setRange(r)}
              className={`rounded px-2 py-1 text-xs font-medium transition ${
                r === range
                  ? "bg-gold text-slate-900"
                  : "bg-slate-700/50 text-slate-300 hover:bg-slate-700"
              }`}
            >
              {r}
            </button>
          ))}
        </div>
      </div>

      {loading && <p className="py-12 text-center text-slate-400">Loading chart…</p>}

      {!loading && error && (
        <p className="py-12 text-center text-rose-400">Failed to load chart data.</p>
      )}

      {!loading && !error && points.length === 0 && (
        <p className="py-12 text-center text-slate-400">
          No price history yet for this range. Data accumulates as prices are polled.
        </p>
      )}

      {!loading && !error && points.length > 0 && (
        <>
          <ResponsiveContainer width="100%" height={240}>
            <AreaChart data={points} margin={{ top: 4, right: 8, left: 8, bottom: 0 }}>
              <defs>
                <linearGradient id={`grad-${symbol}`} x1="0" y1="0" x2="0" y2="1">
                  <stop offset="0%" stopColor={stroke} stopOpacity={0.35} />
                  <stop offset="100%" stopColor={stroke} stopOpacity={0} />
                </linearGradient>
              </defs>
              <CartesianGrid strokeDasharray="3 3" stroke="#334155" />
              <XAxis dataKey="time" tick={{ fill: "#94a3b8", fontSize: 11 }} minTickGap={24} />
              <YAxis
                domain={["auto", "auto"]}
                tick={{ fill: "#94a3b8", fontSize: 11 }}
                width={64}
                tickFormatter={(v: number) => v.toLocaleString(undefined, { maximumFractionDigits: 0 })}
              />
              <Tooltip
                contentStyle={{
                  background: "#0f172a",
                  border: "1px solid #334155",
                  borderRadius: 8,
                  color: "#e2e8f0",
                }}
                formatter={(v: number) => [
                  v.toLocaleString(undefined, { maximumFractionDigits: 2 }),
                  "Close",
                ]}
              />
              <Area
                type="monotone"
                dataKey="close"
                stroke={stroke}
                strokeWidth={2}
                fill={`url(#grad-${symbol})`}
              />
            </AreaChart>
          </ResponsiveContainer>
          {data && !data.dataComplete && (
            <p className="mt-2 text-xs text-amber-400/80">
              Partial data — stored history does not yet cover the full {range} range.
            </p>
          )}
        </>
      )}
    </div>
  );
}
