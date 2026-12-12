CREATE TABLE spot (
    id          BIGINT                   AUTO_INCREMENT PRIMARY KEY,
    label       VARCHAR(50)              NOT NULL,
    dimension   ENUM ('S', 'M', 'L')     NOT NULL,
    description VARCHAR(255),
    floor_id    BIGINT                   NOT NULL,
    active      BOOLEAN                  NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_spot_floor FOREIGN KEY (floor_id) REFERENCES floor (id),

    CONSTRAINT uq_spot_floor_label UNIQUE (floor_id, label)
);
