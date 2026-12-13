CREATE TABLE pricing_strategy_config (
    id            BIGINT                          AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100)                    NOT NULL,
    strategy_type ENUM ('FLAT_FEE', 'TIME_BASED') NOT NULL,
    params        VARCHAR(1000)                   NOT NULL,
    active        BOOLEAN,

    CONSTRAINT uq_pricing_strategy_config_name UNIQUE (name),

    CONSTRAINT uq_pricing_strategy_config_type UNIQUE (strategy_type),
    CONSTRAINT uq_pricing_strategy_config_active UNIQUE (active),
    CONSTRAINT chk_pricing_strategy_config_active CHECK (active IS NULL OR active = TRUE)
);
