interface PriceChangeBadgeProps {
  changeAmount: number;
  changePercent: number;
  currency: string;
}

/**
 * Inline badge showing the signed price change. Uses gain/loss colors with
 * sufficient contrast and an explicit +/- sign for accessibility.
 */
export default function PriceChangeBadge({
  changeAmount,
  changePercent,
  currency,
}: PriceChangeBadgeProps) {
  const positive = changeAmount >= 0;
  const sign = positive ? "+" : "−";
  const abs = Math.abs(changeAmount);
  const absPct = Math.abs(changePercent);

  return (
    <span
      role="status"
      className={`inline-flex items-center gap-1 rounded px-2 py-0.5 text-sm font-medium ${
        positive ? "bg-green-900/40 text-gain" : "bg-red-900/40 text-loss"
      }`}
    >
      <span aria-hidden="true">{positive ? "▲" : "▼"}</span>
      {sign}
      {abs.toLocaleString(undefined, { maximumFractionDigits: 2 })} {currency} ({sign}
      {absPct.toFixed(2)}%)
    </span>
  );
}
