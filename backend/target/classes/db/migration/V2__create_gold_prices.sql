CREATE TABLE gold_prices (
    id          BIGSERIAL     PRIMARY KEY,
    symbol      VARCHAR(16)   NOT NULL,
    price       NUMERIC(18,6) NOT NULL,
    currency    VARCHAR(8)    NOT NULL,
    source      VARCHAR(64)   NOT NULL,
    recorded_at TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE INDEX idx_gold_prices_symbol_time ON gold_prices(symbol, recorded_at DESC);

-- Prevent duplicate snapshots within the same second. The 3-argument date_trunc
-- (with explicit time zone) is IMMUTABLE, which Postgres requires for index expressions.
CREATE UNIQUE INDEX idx_gold_prices_dedup
    ON gold_prices(symbol, date_trunc('second', recorded_at, 'UTC'));
