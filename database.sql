 CREATE DATABASE crms_db;
USE crms_db;
CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    branch VARCHAR(50) NOT NULL,
    cgpa DECIMAL(3,2) NOT NULL,
    skills VARCHAR(255),
    contact VARCHAR(15),
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);
CREATE TABLE companies (
    company_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    role VARCHAR(100) NOT NULL,
    package DECIMAL(10,2),
    eligibility_cgpa DECIMAL(3,2),
    eligibility_branch VARCHAR(50),
    deadline DATE
);
CREATE TABLE applications (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    company_id INT,
    status ENUM('Applied','Shortlisted','Selected','Rejected') DEFAULT 'Applied',
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (company_id) REFERENCES companies(company_id) ON DELETE CASCADE
);
CREATE TABLE admins (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);
INSERT INTO admins (name, username, password)
VALUES ('Placement Officer', 'admin', 'admin123');

INSERT INTO companies (company_name, role, package, eligibility_cgpa, eligibility_branch, deadline)
VALUES 
('TCS', 'Software Engineer', 4.50, 6.0, 'CSE', '2025-12-31'),
('Infosys', 'System Engineer', 3.60, 6.5, 'CSE', '2025-12-31');

select * from students;
ALTER TABLE students DROP COLUMN salt;
select*from students;
select * from companies;

