-- Create schema with underscore (avoid hyphens)
CREATE SCHEMA IF NOT EXISTS university_cms;

-- Use schema-qualified table names
SET search_path TO university_cms;

-- Schedules table (must be created first for FK references)
CREATE TABLE IF NOT EXISTS schedules (
    schedule_id BIGSERIAL PRIMARY KEY,
    owner_id BIGINT,
    day_of_month INT NOT NULL,
    day_of_week VARCHAR(10) NOT NULL
);

-- Unified Users table for SINGLE_TABLE inheritance
CREATE TABLE IF NOT EXISTS users (
    user_id BIGSERIAL PRIMARY KEY,
    user_type VARCHAR(20) NOT NULL, -- Discriminator: 'ADMIN', 'TEACHER', 'STUDENT'
    full_name VARCHAR(255) NOT NULL,
    alias VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    -- Student-specific fields
    major VARCHAR(50),
    year INT,
    -- Teacher/Student-specific fields
    schedule_id BIGINT,
    -- Add more subclass-specific fields as needed
    CONSTRAINT fk_users_schedule
        FOREIGN KEY (schedule_id) REFERENCES schedules(schedule_id)
);

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
    course_id BIGSERIAL PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL UNIQUE,
    course_description TEXT
);

-- Timeslots table
CREATE TABLE IF NOT EXISTS timeslots (
    timeslot_id BIGSERIAL PRIMARY KEY,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    activity VARCHAR(50) NOT NULL,
    room VARCHAR(50) NOT NULL,
    schedule_id BIGINT NOT NULL,
    CONSTRAINT fk_timeslots_schedule
        FOREIGN KEY (schedule_id) REFERENCES schedules(schedule_id)
);

-- Users-Courses join table (replaces students_courses and teachers_courses)
CREATE TABLE IF NOT EXISTS users_courses (
    user_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, course_id),
    CONSTRAINT fk_users_courses_user
        FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_users_courses_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- If you want to keep track of roles in the join table, you can add a role column:
-- ALTER TABLE users_courses ADD COLUMN role VARCHAR(20);

-- Remove the old admins, students, teachers, students_courses, and teachers_courses tables if they exist:
DROP TABLE IF EXISTS admins CASCADE;
DROP TABLE IF EXISTS students CASCADE;
DROP TABLE IF EXISTS teachers CASCADE;
DROP TABLE IF EXISTS students_courses CASCADE;
DROP TABLE IF EXISTS teachers_courses CASCADE;