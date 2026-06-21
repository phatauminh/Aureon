CREATE TYPE notification_type AS ENUM ('PRICE_ALERT');

CREATE TABLE notifications (
    id           UUID              PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id      UUID              NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    type         notification_type NOT NULL,
    reference_id UUID,
    title        VARCHAR(255)      NOT NULL,
    body         TEXT              NOT NULL,
    is_read      BOOLEAN           NOT NULL DEFAULT false,
    created_at   TIMESTAMPTZ       NOT NULL DEFAULT now()
);

CREATE INDEX idx_notifications_user_unread
    ON notifications(user_id, is_read) WHERE is_read = false;
