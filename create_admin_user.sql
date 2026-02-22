-- Run this SQL once in the main DB to create the admin user
-- Password here is "Admin@2024!" — change it after first login!
-- BCrypt hash of "Admin@2024!"
INSERT INTO users (id, email, password, auth_provider, role, created_date, updated_date)
VALUES (
    UUID(),
    'admin@findtruelove.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    'PASSWORD',
    'ROLE_ADMIN',
    NOW(),
    NOW()
);
