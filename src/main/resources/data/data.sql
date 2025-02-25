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
