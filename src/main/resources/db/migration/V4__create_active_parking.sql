CREATE TABLE active_parking (
    id         BIGINT    AUTO_INCREMENT PRIMARY KEY,
    ticket_id  UUID      NOT NULL,
    spot_id    BIGINT    NOT NULL,
    vehicle_id BIGINT    NOT NULL,
    start_time TIMESTAMP NOT NULL,

    CONSTRAINT fk_active_parking_spot FOREIGN KEY (spot_id) REFERENCES spot (id),

    CONSTRAINT fk_active_parking_vehicle FOREIGN KEY (vehicle_id) REFERENCES vehicle (id),

    CONSTRAINT uq_active_parking_ticket UNIQUE (ticket_id),

    CONSTRAINT uq_active_parking_spot UNIQUE (spot_id),

    CONSTRAINT uq_active_parking_vehicle UNIQUE (vehicle_id)
);
