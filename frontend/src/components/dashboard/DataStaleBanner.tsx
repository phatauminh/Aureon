interface DataStaleBannerProps {
  lastUpdated?: string;
}

/**
 * Warning bar shown when the live feed is unavailable and displayed prices are
 * the last known cached values.
 */
export default function DataStaleBanner({ lastUpdated }: DataStaleBannerProps) {
  return (
    <div
      role="alert"
      className="mb-4 rounded-lg border border-amber-600 bg-amber-900/30 px-4 py-2 text-sm text-amber-200"
    >
      ⚠️ Live price feed is currently unavailable. Showing last known values
      {lastUpdated ? ` from ${new Date(lastUpdated).toLocaleString()}` : ""}.
    </div>
  );
}
