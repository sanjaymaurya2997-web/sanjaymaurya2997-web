CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    roll_no VARCHAR(30) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120),
    phone VARCHAR(20),
    course VARCHAR(80) NOT NULL,
    semester INT NOT NULL,
    gender VARCHAR(20),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Optional sample records
INSERT INTO students (roll_no, full_name, email, phone, course, semester, gender, address)
VALUES
('STU001', 'Aman Kumar', 'aman@example.com', '9876543210', 'BCA', 3, 'Male', 'Noida')
ON DUPLICATE KEY UPDATE roll_no = VALUES(roll_no);