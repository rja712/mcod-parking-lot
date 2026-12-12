CREATE TABLE parking_record (
    id                  BIGINT    PRIMARY KEY,
    spot_id             BIGINT    NOT NULL,
    vehicle_id          BIGINT    NOT NULL,
    start_time          TIMESTAMP NOT NULL,
    end_time            TIMESTAMP NOT NULL,
    bill_generated      BOOLEAN  NOT NULL DEFAULT FALSE,

    CONSTRAINT fk_parking_record_spot FOREIGN KEY (spot_id) REFERENCES spot (id),

    CONSTRAINT fk_parking_record_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicle (id),

    CONSTRAINT chk_parking_record_time CHECK (end_time >= start_time)
);
