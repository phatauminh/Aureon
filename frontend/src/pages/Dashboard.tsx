import { useLivePriceStream } from "../api/pricesApi";
import LivePriceCard from "../components/dashboard/LivePriceCard";
import DataStaleBanner from "../components/dashboard/DataStaleBanner";
import PriceTrendChart from "../components/dashboard/PriceTrendChart";

const SYMBOLS = ["XAU/USD", "XAU/VND"];

function SymbolPanel({ symbol }: { symbol: string }) {
  const { price, error } = useLivePriceStream(symbol);

  if (!price) {
    return (
      <div className="rounded-xl border border-slate-700 bg-slate-800/30 p-5 text-slate-400">
        Loading {symbol}…
      </div>
    );
  }

  return (
    <div className="space-y-2">
      {(error || price.stale) && <DataStaleBanner lastUpdated={price.recordedAt} />}
      <LivePriceCard data={price} />
    </div>
  );
}

export default function Dashboard() {
  return (
    <section className="space-y-8">
      <div>
        <h1 className="mb-4 text-2xl font-bold text-slate-100">Live Gold Prices</h1>
        <div className="grid grid-cols-1 gap-6 md:grid-cols-2">
          {SYMBOLS.map((symbol) => (
            <SymbolPanel key={symbol} symbol={symbol} />
          ))}
        </div>
      </div>
      <div>
        <h2 className="mb-4 text-xl font-bold text-slate-100">Price Trend</h2>
        <div className="grid grid-cols-1 gap-6 md:grid-cols-2">
          {SYMBOLS.map((symbol) => (
            <PriceTrendChart key={symbol} symbol={symbol} />
          ))}
        </div>
      </div>
    </section>
  );
}
