CREATE DATABASE IF NOT EXISTS ShopClothes;
USE ShopClothes;

CREATE TABLE IF NOT EXISTS USER (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    fullname VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'user'
);

CREATE TABLE IF NOT EXISTS PRODUCT (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    price DOUBLE NOT NULL,
    description TEXT,
    image VARCHAR(255),
    category VARCHAR(100),
    stock INT DEFAULT 0
);

-- Sample Data
INSERT INTO USER (username, password, fullname, email, role) VALUES 
('admin', '8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918', 'Admin User', 'admin@shop.com', 'admin'), -- password: admin (SHA-256)
('user', '04f8996da763b7a969b1028ee3007569eaf3a635486ddab211d512c85b9df8fb', 'Normal User', 'user@shop.com', 'user'); -- password: user (SHA-256)

INSERT INTO PRODUCT (name, price, description, image, category, stock) VALUES 
('T-Shirt Basic', 19.99, 'Cotton T-Shirt', 'tshirt.jpg', 'Tops', 100),
('Jeans Slim Fit', 49.99, 'Blue Denim Jeans', 'jeans.jpg', 'Bottoms', 50),
('Jacket Leather', 89.99, 'Genuine Leather Jacket', 'jacket.jpg', 'Outerwear', 20);
