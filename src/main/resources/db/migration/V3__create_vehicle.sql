CREATE TABLE vehicle (
    id                  BIGINT                        AUTO_INCREMENT PRIMARY KEY,
    registration_number VARCHAR(20)                   NOT NULL,
    type                ENUM ('CAR', 'BIKE', 'TRUCK') NOT NULL,

    CONSTRAINT uq_vehicle_registration UNIQUE (registration_number)
);
