INSERT INTO users (uuid, name, email, password, created_at, updated_at, user_type)
VALUES
    ('11111111-1111-1111-1111-111111111111', 'Alice Customer', 'alice@example.com', 'password', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Customer'),
    ('22222222-2222-2222-2222-222222222222', 'Bob Admin', 'bob@example.com', 'password', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Admin'),
    ('33333333-3333-3333-3333-333333333333', 'Charlie Technician','charlie@example.com', 'password', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Technician'),
    ('44444444-4444-4444-4444-444444444444', 'Dave SuperAdmin', 'dave@example.com', 'password', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'SuperAdmin');

-- Insert into child tables
INSERT INTO customers (uuid)
VALUES ('11111111-1111-1111-1111-111111111111');

INSERT INTO admins (uuid)
VALUES ('22222222-2222-2222-2222-222222222222');

INSERT INTO technicians (uuid)
VALUES ('33333333-3333-3333-3333-333333333333');

INSERT INTO super_admins (uuid)
VALUES ('44444444-4444-4444-4444-444444444444');
