CREATE TYPE alert_direction AS ENUM ('ABOVE', 'BELOW');
CREATE TYPE alert_status    AS ENUM ('ACTIVE', 'TRIGGERED', 'CANCELLED');

CREATE TABLE price_alerts (
    id              UUID            PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id         UUID            NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    symbol          VARCHAR(16)     NOT NULL,
    threshold_price NUMERIC(18,6)   NOT NULL,
    currency        VARCHAR(8)      NOT NULL,
    direction       alert_direction NOT NULL,
    status          alert_status    NOT NULL DEFAULT 'ACTIVE',
    created_at      TIMESTAMPTZ     NOT NULL DEFAULT now(),
    triggered_at    TIMESTAMPTZ,
    trigger_price   NUMERIC(18,6)
);

CREATE INDEX idx_alerts_user       ON price_alerts(user_id);
CREATE INDEX idx_alerts_active_sym ON price_alerts(symbol, status) WHERE status = 'ACTIVE';
