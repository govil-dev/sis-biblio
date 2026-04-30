CREATE TABLE IF NOT EXISTS orders (
    id           VARCHAR(36)    NOT NULL PRIMARY KEY,
    order_number VARCHAR(30)    NOT NULL UNIQUE,
    customer_id  VARCHAR(36)    NOT NULL,
    status       VARCHAR(30)    NOT NULL,
    payment_method VARCHAR(30)  NOT NULL,
    total_amount NUMERIC(19, 4) NOT NULL,
    created_at   TIMESTAMPTZ    NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_orders_customer_created ON orders (customer_id, created_at);

CREATE TABLE IF NOT EXISTS order_items (
    id             VARCHAR(36)    NOT NULL PRIMARY KEY,
    order_id       VARCHAR(36)    NOT NULL REFERENCES orders (id),
    product_id     VARCHAR(36)    NOT NULL,
    quantity       INT            NOT NULL CHECK (quantity > 0),
    original_price NUMERIC(19, 4) NOT NULL,
    final_price    NUMERIC(19, 4) NOT NULL
);

CREATE TABLE IF NOT EXISTS outbox_events (
    id           VARCHAR(36)  NOT NULL PRIMARY KEY,
    event_type   VARCHAR(100) NOT NULL,
    aggregate_id VARCHAR(36)  NOT NULL,
    payload      TEXT         NOT NULL,
    published    BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMPTZ  NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_outbox_unpublished ON outbox_events (published) WHERE published = FALSE;
