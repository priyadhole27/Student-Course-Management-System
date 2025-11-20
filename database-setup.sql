-- Create database
CREATE DATABASE IF NOT EXISTS student_course_db;

-- Use the database
USE student_course_db;

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

-- Create courses table
CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    description TEXT
);

-- Insert sample data (optional)
INSERT INTO students (name, email) VALUES 
('John Doe', 'john.doe@email.com'),
('Jane Smith', 'jane.smith@email.com');

INSERT INTO courses (course_name, description) VALUES 
('Java Programming', 'Introduction to Java programming language'),
('Database Systems', 'Learn about relational databases and SQL');
