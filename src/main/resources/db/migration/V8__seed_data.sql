INSERT INTO floor (display_name)
VALUES ('Ground'),
       ('First'),
       ('Second');


INSERT INTO spot (label, dimension, description, floor_id, active)
SELECT v.label, v.dimension, v.description, f.id, v.active
FROM (VALUES ('G-01', 'S', 'Ground floor small spot', 'Ground', TRUE),
             ('G-02', 'M', 'Ground floor medium spot', 'Ground', TRUE),
             ('G-03', 'L', 'Ground floor large spot', 'Ground', TRUE),
             ('F-01', 'S', 'First floor small spot', 'First', TRUE),
             ('F-02', 'M', 'First floor medium spot', 'First', TRUE),
             ('F-03', 'L', 'First floor large spot under repair', 'First', FALSE),
             ('S-01', 'M', 'Second floor medium spot', 'Second', TRUE)
     ) AS v (label, dimension, description, floor_name, active)
JOIN floor f ON f.display_name = v.floor_name;


INSERT INTO vehicle (registration_number, type)
VALUES ('KA01AB1234', 'CAR'),
       ('KA02CD5678', 'BIKE'),
       ('KA03EF9012', 'TRUCK'),
       ('KA04GH3456', 'CAR');


INSERT INTO active_parking (ticket_id, spot_id, vehicle_id, start_time)
SELECT UUID '00000000-0000-0000-0000-000000001000', s.id, v.id, TIMESTAMP '2026-12-12 18:00:00'
FROM spot s
JOIN vehicle v ON v.registration_number = 'KA01AB1234'
WHERE s.label = 'G-02';


INSERT INTO parking_record (ticket_id, spot_id, vehicle_id, start_time, end_time)
SELECT UUID '00000000-0000-0000-0000-000000000001', s.id, v.id, TIMESTAMP '2026-12-12 08:00:00', TIMESTAMP '2026-12-12 10:30:00'
FROM spot s
JOIN vehicle v ON v.registration_number = 'KA02CD5678'
WHERE s.label = 'G-01';

INSERT INTO parking_record (ticket_id, spot_id, vehicle_id, start_time, end_time)
SELECT UUID '00000000-0000-0000-0000-000000000002', s.id, v.id, TIMESTAMP '2026-12-12 09:00:00', TIMESTAMP '2026-12-12 14:00:00'
FROM spot s
JOIN vehicle v ON v.registration_number = 'KA03EF9012'
WHERE s.label = 'G-03';


INSERT INTO billing (parking_record_id, amount, status)
SELECT id, 50.00, 'PAID'
FROM parking_record
WHERE ticket_id = UUID '00000000-0000-0000-0000-000000000001';

INSERT INTO billing (parking_record_id, amount, status)
SELECT id, 300.00, 'PENDING'
FROM parking_record
WHERE ticket_id = UUID '00000000-0000-0000-0000-000000000002';


INSERT INTO pricing_strategy_config (name, strategy_type, params, active)
VALUES ('Standard flat fee', 'FLAT_FEE', '{"feeByVehicleType": {"BIKE": 40.00, "CAR": 100.00, "TRUCK": 250.00}}', TRUE),
       ('Standard hourly', 'TIME_BASED', '{"ratePerHourByVehicleType": {"BIKE": 10.00, "CAR": 40.00, "TRUCK": 80.00}}', NULL);
