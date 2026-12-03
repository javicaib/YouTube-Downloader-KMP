CREATE TABLE credit_package (
                                id            UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
                                code          VARCHAR(15) NOT NULL UNIQUE,
                                credits       INTEGER      NOT NULL CHECK (credits > 0),
                                price_amount  INTEGER      NOT NULL CHECK (price_amount >= 0),
                                active        BOOLEAN      NOT NULL DEFAULT TRUE,
                                created_at    TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
                                updated_at    TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_credit_package_active ON credit_package(active) WHERE active = TRUE;