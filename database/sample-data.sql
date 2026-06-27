USE campus_lost_found;

INSERT INTO categories (name, description) VALUES
('Electronics', 'Phones, laptops, chargers, and gadgets'),
('Books', 'Textbooks, notebooks, and library books'),
('ID Cards', 'College IDs and access cards'),
('Bags', 'Backpacks, laptop bags, and pouches'),
('Keys', 'Room, vehicle, and locker keys');

-- Register users through the app so passwords are BCrypt encoded.
-- To promote your own local test account to admin:
-- UPDATE users SET role = 'ADMIN' WHERE email = 'your-email@example.com';
