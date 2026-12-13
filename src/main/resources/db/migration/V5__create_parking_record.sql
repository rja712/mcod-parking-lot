CREATE TABLE parking_record (
    id                  BIGINT    AUTO_INCREMENT PRIMARY KEY,
    ticket_id           UUID      NOT NULL,
    spot_id             BIGINT    NOT NULL,
    vehicle_id          BIGINT    NOT NULL,
    start_time          TIMESTAMP NOT NULL,
    end_time            TIMESTAMP NOT NULL,

    CONSTRAINT fk_parking_record_spot FOREIGN KEY (spot_id) REFERENCES spot (id),

    CONSTRAINT fk_parking_record_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicle (id),

    CONSTRAINT uq_parking_record_ticket UNIQUE (ticket_id),

    CONSTRAINT chk_parking_record_time CHECK (end_time >= start_time)
);
