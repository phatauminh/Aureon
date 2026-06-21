import type { GoldPrice } from "../../types/price";
import PriceChangeBadge from "./PriceChangeBadge";

interface LivePriceCardProps {
  data: GoldPrice;
}

/**
 * Displays a single instrument's live price, currency, change badge, and the
 * last-updated timestamp.
 */
export default function LivePriceCard({ data }: LivePriceCardProps) {
  const updated = new Date(data.recordedAt).toLocaleTimeString();

  return (
    <div className="rounded-xl border border-slate-700 bg-slate-800/50 p-5 shadow">
      <div className="flex items-center justify-between">
        <h2 className="text-lg font-semibold text-slate-100">{data.symbol}</h2>
        <PriceChangeBadge
          changeAmount={data.changeAmount}
          changePercent={data.changePercent}
          currency={data.currency}
        />
      </div>
      <p className="mt-3 text-3xl font-bold text-gold">
        {data.price.toLocaleString(undefined, { maximumFractionDigits: 2 })}{" "}
        <span className="text-base font-normal text-slate-400">{data.currency}</span>
      </p>
      <p className="mt-2 text-xs text-slate-500">
        Last updated {updated} · {data.source}
      </p>
    </div>
  );
}
