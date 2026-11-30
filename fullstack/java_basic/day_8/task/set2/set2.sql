-- 1. Create database named company_db
CREATE DATABASE company_db;
USE company_db;

-- 2. Create the employees table
CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DOUBLE
);

-- 3. Insert one employee record
INSERT INTO employees (employee_id, employee_name, designation, department, salary)
VALUES (101, 'Arjun Reddy', 'Software Engineer', 'IT', 45000.00);

-- 4. Display employees whose salary is greater than 30000
SELECT * FROM employees WHERE salary > 30000;

-- 5. Delete an employee whose ID is 105
DELETE FROM employees WHERE employee_id = 105;