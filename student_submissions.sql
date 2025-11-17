-- Student Project Submission Database (MySQL)
-- Copy-paste this into MySQL Workbench and run.

-- 1) Create database
CREATE DATABASE IF NOT EXISTS student_submissions_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_submissions_db;

-- 2) Create table
CREATE TABLE IF NOT EXISTS submissions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  project_title VARCHAR(255) NOT NULL,
  submission_date VARCHAR(20) NOT NULL,
  status VARCHAR(50) NOT NULL DEFAULT 'Submitted'
);

-- 3) Insert sample data
INSERT INTO submissions (name, project_title, submission_date, status) VALUES
('Alice', 'Library Management System', '2025-11-01', 'Submitted'),
('Bob', 'Weather App', '2025-11-03', 'Reviewed');

-- Now the Java app expects the database named 'student_submissions_db' and the table 'submissions'.
