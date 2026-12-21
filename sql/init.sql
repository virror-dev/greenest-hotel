CREATE DATABASE IF NOT EXISTS greenest_db;
USE greenest_db;

DROP TABLE IF EXISTS plants;

CREATE TABLE plants (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    plant_type VARCHAR(30) NOT NULL CHECK (plant_type IN ('PALM', 'CACTUS', 'CARNIVOROUS')),
    length_meters DECIMAL(6,2) NOT NULL CHECK (length_meters > 0)
);

INSERT INTO plants (name, plant_type, length_meters) VALUES
    ('Igge', 'CACTUS', 0.20),
    ('Laura', 'PALM', 5.00),
    ('Meatloaf', 'CARNIVOROUS', 0.70),
    ('Olof', 'PALM', 1.00);
