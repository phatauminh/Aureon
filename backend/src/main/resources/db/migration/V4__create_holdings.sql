CREATE TABLE holdings (
    id                UUID          PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id           UUID          NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    symbol            VARCHAR(16)   NOT NULL,
    quantity          NUMERIC(18,6) NOT NULL CHECK (quantity > 0),
    purchase_price    NUMERIC(18,6) NOT NULL CHECK (purchase_price > 0),
    purchase_currency VARCHAR(8)    NOT NULL,
    purchase_date     DATE          NOT NULL,
    notes             TEXT,
    created_at        TIMESTAMPTZ   NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ   NOT NULL DEFAULT now()
);

CREATE INDEX idx_holdings_user ON holdings(user_id);
