CREATE TABLE billing (
    parking_record_id BIGINT                   PRIMARY KEY,
    amount            DECIMAL(10, 2)           NOT NULL,
    status            ENUM ('PAID', 'PENDING') NOT NULL DEFAULT 'PENDING',

    CONSTRAINT fk_billing_parking_record FOREIGN KEY (parking_record_id) REFERENCES parking_record (id),

    CONSTRAINT chk_billing_amount CHECK (amount >= 0)
);
