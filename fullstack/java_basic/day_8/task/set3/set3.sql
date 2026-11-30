-- 1. Create database named store_db
CREATE DATABASE store_db;
USE store_db;

-- 2. Create the products table
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    price DOUBLE,
    stock_quantity INT
);

-- 3. Insert one product record
INSERT INTO products (product_id, product_name, category, price, stock_quantity)
VALUES (201, 'Wireless Mouse', 'Electronics', 1250.00, 25);

-- 4. Display products whose price is greater than 1000
SELECT * FROM products WHERE price > 1000;

-- 5. Update the stock quantity of a product whose ID is 201
UPDATE products SET stock_quantity = 40 WHERE product_id = 201;