CREATE DATABASE IF NOT EXISTS careertrack;
USE careertrack;
CREATE TABLE IF NOT EXISTS job_applications(
 id INT PRIMARY KEY AUTO_INCREMENT,
 company VARCHAR(120) NOT NULL,
 role VARCHAR(120) NOT NULL,
 location VARCHAR(120),
 salary VARCHAR(60),
 status VARCHAR(20) NOT NULL DEFAULT 'APPLIED',
 applied_date DATE,
 interview_date DATE,
 notes TEXT
);
