INSERT INTO users (uuid, first_name, last_name, username, email, password, created_at, updated_at, user_type)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'bob', 'sponge','customer', 'customer@example.com', '$2a$10$7KoHadmIhA78QNenXHtEeuOiLJLYbe35XdUU8dKBVaPgM9CfxnSEm', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Customer'),
    ('22222222-2222-2222-2222-222222222222', 'star', 'patrik','technician', 'technician@example.com', '$2a$10$rPfEM6LqOBakAcCjjbeiS.3meHjOTxsEyADgZ1.kepxEMQK7VRyPm', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Technician'),
    ('33333333-3333-3333-3333-333333333333', 'george', 'lucas','admin','admin@example.com', '$2a$10$8N4IGRLlQxPoWz6fOB1Tn./nWLbodrZVcHoMZTMi9Xn2USlbENc3e', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Admin'),
    ('44444444-4444-4444-4444-444444444444', 'man', 'super','superadmin', 'superadmin@example.com', '$2a$10$PRilLH54M5rqaYPRjCAJEuV6U35TO/Lo4mAjBbdoFAluOTNm4LSoG', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'SuperAdmin'),
    ('22222222-1111-1111-1111-111111111111', 'jeff', 'beer','customer2', 'customer2@example.com', '$2a$10$xCkJDcFjj7cUBscWiiBN1eH8NzVrpiyTrho2llLnEqrkP.FuSAzN.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Customer');

-- Insert into child tables
INSERT INTO customers (uuid)
VALUES
    ('11111111-1111-1111-1111-111111111111'),
    ('22222222-1111-1111-1111-111111111111');

INSERT INTO technicians (uuid)
VALUES ('22222222-2222-2222-2222-222222222222');

INSERT INTO admins (uuid)
VALUES ('33333333-3333-3333-3333-333333333333');

INSERT INTO super_admins (uuid)
VALUES ('44444444-4444-4444-4444-444444444444');


/*
 Adding Bikes
 */

-- Insert Motors
INSERT INTO motors (uuid, motor_type, max_assistance, max_motor_power, nominal_motor_power, motor_torque) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Mid-drive', 400, 750, 250, 85),
    ('22222222-2222-2222-2222-222222222222', 'Hub motor', 300, 500, 250, 60),
    ('33333333-3333-3333-3333-333333333333', 'Mid-drive', 450, 800, 350, 90),
    ('44444444-4444-4444-4444-444444444444', 'Rear-hub motor', 350, 600, 250, 70),
    ('55555555-5555-5555-5555-555555555555', 'Mid-drive', 500, 1000, 500, 100);


-- Insert Gear Systems
INSERT INTO gear_systems (uuid, gear_name, gear_type, front_gears, back_gears) VALUES
    ('66666666-6666-6666-6666-666666666666', 'Shimano Nexus 7', 'Internal Hub', 1, 7),
    ('77777777-7777-7777-7777-777777777777', 'Shimano Deore XT', 'Derailleur', 3, 10),
    ('88888888-8888-8888-8888-888888888888', 'Enviolo Trekking', 'CVT (Continuous Variable)', 1, 1),
    ('99999999-9999-9999-9999-999999999999', 'SRAM GX Eagle', 'Derailleur', 1, 12),
    ('10101010-1010-1010-1010-101010101010', 'Rohloff Speedhub 14', 'Internal Hub', 1, 14);

-- Insert Bikes
INSERT INTO bikes (uuid, brand_name, model_name, drive_type, motor_id, gear_system_id, created_at, updated_at) VALUES
    ('11111111-1111-1111-1111-111111111111', 'Trek', 'Allant+ 7', 'CHAIN', '22222222-2222-2222-2222-222222222222', '66666666-6666-6666-6666-666666666666', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('22222222-2222-2222-2222-222222222222', 'Specialized', 'Turbo Vado 4.0', 'BELT', '33333333-3333-3333-3333-333333333333', '77777777-7777-7777-7777-777777777777', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('33333333-3333-3333-3333-333333333333', 'Canyon', 'Pathlite:ON 7', 'CHAIN', '44444444-4444-4444-4444-444444444444', '88888888-8888-8888-8888-888888888888', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('44444444-4444-4444-4444-444444444444', 'Haibike', 'Trekking 6', 'BELT', '55555555-5555-5555-5555-555555555555', '99999999-9999-9999-9999-999999999999', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

/*
 CUSTOMER BIKES
 */
-- Insert Batteries
INSERT INTO batteries (uuid, capacity, health, battery_health, created_at, updated_at)
VALUES
    ('22222222-2222-2222-2222-222222222222', 500.0, 100.0, 'EXCELLENT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('33333333-3333-3333-3333-333333333333', 450.0, 85.0, 'GOOD', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('44444444-4444-4444-4444-444444444444', 400.0, 60.0, 'FAIR', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('55555555-5555-5555-5555-555555555555', 350.0, 40.0, 'POOR', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('66666666-6666-6666-6666-666666666666', 300.0, 25.0, 'CRITICAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


-- Insert Customer Bikes
INSERT INTO customer_bikes (uuid, bike_name, frame_number, bike_size, odometer_reading, battery_id, customer_id, bike_id, created_at, updated_at)
VALUES
    ('33333333-3333-3333-3333-333333333333', 'My Bike', 123456, 'L', 1200.5, '22222222-2222-2222-2222-222222222222', '11111111-1111-1111-1111-111111111111', '11111111-1111-1111-1111-111111111111', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('44444444-4444-4444-4444-444444444444', 'Wifes Bike', 123457, 'M', 450.0, '33333333-3333-3333-3333-333333333333', '11111111-1111-1111-1111-111111111111', '22222222-2222-2222-2222-222222222222', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ('55555555-5555-5555-5555-555555555555', 'Customer 2 Bike', 123458, 'S', 0.0, '44444444-4444-4444-4444-444444444444', '22222222-1111-1111-1111-111111111111', '33333333-3333-3333-3333-333333333333', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

--Insert Locations
INSERT INTO locations (uuid, workshop_name, address, city, country, postal_code, created_at, updated_at)
VALUES
    ('550e8400-e29b-41d4-a716-446655440001', 'Antwerp Bike Repair', 'Lange Kievitstraat 50', 'Antwerp', 'Belgium', '2018', NOW(), NOW()),
    ('550e8400-e29b-41d4-a716-446655440002', 'Mechelen E-Bike Center', 'Hanswijkstraat 5', 'Mechelen', 'Belgium', '2800', NOW(), NOW()),
    ('550e8400-e29b-41d4-a716-446655440003', 'Ghent Cycle Hub', 'Veldstraat 78', 'Ghent', 'Belgium', '9000', NOW(), NOW()),
    ('550e8400-e29b-41d4-a716-446655440004', 'Brussels Urban Bikes', 'Rue du Midi 146', 'Brussels', 'Belgium', '1000', NOW(), NOW());

--Insert Scores
INSERT INTO scores (uuid, score, grade)
VALUES
    ('660e8400-e29b-41d4-a716-446655440001', 95, 'EXCELLENT'),
    ('660e8400-e29b-41d4-a716-446655440002', 82, 'VERY_GOOD'),
    ('660e8400-e29b-41d4-a716-446655440003', 70, 'GOOD'),
    ('660e8400-e29b-41d4-a716-446655440004', 50, 'AVERAGE');


-- Insert Tests with location and score
INSERT INTO tests (uuid, test_status, customer_bike_uuid, technician_uuid, score_uuid, location_uuid, created_at, updated_at)
VALUES
    ('550e8400-e29b-41d4-a716-446655440000', 'COMPLETED',
     '33333333-3333-3333-3333-333333333333', '22222222-2222-2222-2222-222222222222',
     '660e8400-e29b-41d4-a716-446655440001',
     '550e8400-e29b-41d4-a716-446655440001',
     NOW(), NOW()),

    ('fa26b989-9679-4525-825a-aabc638c8d94', 'PRE_TEST',
     '33333333-3333-3333-3333-333333333333', '22222222-2222-2222-2222-222222222222',
     '660e8400-e29b-41d4-a716-446655440002',
     '550e8400-e29b-41d4-a716-446655440002',
     NOW(), NOW()),

    ('eb8267d5-f7d0-49d7-b330-21147b8e510c', 'COMPLETED',
     '44444444-4444-4444-4444-444444444444', '22222222-2222-2222-2222-222222222222',
     '660e8400-e29b-41d4-a716-446655440003',
     '550e8400-e29b-41d4-a716-446655440003',
     NOW(), NOW()),

    ('9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_ASSIGNED',
     '44444444-4444-4444-4444-444444444444', null,
     '660e8400-e29b-41d4-a716-446655440003',
     '550e8400-e29b-41d4-a716-446655440003',
     NOW(), NOW()),

    ('17277e3a-3bb2-4f39-a164-02ed3558eca9', 'TESTING',
     '55555555-5555-5555-5555-555555555555', '22222222-2222-2222-2222-222222222222',
     '660e8400-e29b-41d4-a716-446655440004',
     '550e8400-e29b-41d4-a716-446655440004',
     NOW(), NOW());

-- Insert planned tests with randomly generated UUIDs and static test durations
INSERT INTO planned_tests (uuid, test_name, test_duration) VALUES
    ('fb3a49f0-18c6-4c28-b406-dfe99f321a0e', 'FULL_POWER', 'LONG'),
    ('d9c77d1f-76e5-4c68-b3b1-5cd812742f6d', 'BATTERY_CAPACITY', 'MEDIUM'),
    ('d6a52794-b4d9-4a8b-b4b0-5dfcd322bff7', 'TIRE_QUALITY', 'LONG'),
    ('456fa569-4c10-4f07-9d7b-b45e25c1f01b', 'BRAKE', 'SHORT'),
    ('9f25d6f6-9a1d-4382-b50a-3a07d1b2b3b9', 'LIGHTING', 'MEDIUM'),
    ('d90f5295-530d-4c38-bd42-df6bb48f7876', 'VIBRATION', 'SHORT');

-- Insert into checks table with fixed UUIDs
INSERT INTO checks (uuid, name, description) VALUES
    ('550e8400-e29b-41d4-a716-446655440000', 'Roller torque', 'Roller torque is sufficient'),
    ('550e8400-e29b-41d4-a716-446655440001', 'Belt connection', 'Belt connection is properly tensioned'),
    ('550e8400-e29b-41d4-a716-446655440002', 'Data network', 'Bike''s data network connection is working'),
    ('550e8400-e29b-41d4-a716-446655440003', 'Wheels secured', 'Wheels are secured'),
    ('550e8400-e29b-41d4-a716-446655440004', 'Tire pressure', 'Tire pressure is optimal');

-- Insert into test checks table with fixed UUIDs
INSERT INTO test_checks (uuid, check_id, test_id, is_done, notes) VALUES
    ('95c99ceb-ebd3-4eae-b8a7-6aab87d0b6f9', '550e8400-e29b-41d4-a716-446655440000', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', false, null),
    ('05b60373-8741-4b8d-86d2-d06139c15881', '550e8400-e29b-41d4-a716-446655440001', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', false, null),
    ('5096039f-40fa-4552-a5d9-f813438fc64e', '550e8400-e29b-41d4-a716-446655440002', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', false, null),
    ('c9265f8d-f55e-4564-8b9e-f3a6c4bff5ad', '550e8400-e29b-41d4-a716-446655440003', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', false, null),
    ('1b89be27-a24b-49d2-9938-f39aab56a46b', '550e8400-e29b-41d4-a716-446655440004', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', false, null);


-- Insert into test planned tests table with fixed UUIDs
INSERT INTO test_planned_tests (uuid, planned_test_uuid, test_uuid, status) VALUES
    ('7fb1f316-83ee-4aea-8f24-71ca9916d8e8', 'fb3a49f0-18c6-4c28-b406-dfe99f321a0e', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED'),
    ('f0e0ea79-7514-45d4-899e-a1d583159c2c', 'd9c77d1f-76e5-4c68-b3b1-5cd812742f6d', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED'),
    ('f149cabf-ecbb-485b-85b8-eb7b1ae76b71', 'd6a52794-b4d9-4a8b-b4b0-5dfcd322bff7', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED'),
    ('8be06525-2d91-41d7-b3df-ee4df6ddf58c', '456fa569-4c10-4f07-9d7b-b45e25c1f01b', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED'),
    ('7766b3dd-7042-407a-9327-83bc699548f6', '9f25d6f6-9a1d-4382-b50a-3a07d1b2b3b9', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED'),
    ('dd7fea20-96fc-49c8-8bcf-e175de976440', 'd90f5295-530d-4c38-bd42-df6bb48f7876', '9ece4c6f-6bca-430e-8fb6-630f099a0d5e', 'NOT_STARTED');