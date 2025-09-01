-- Create schema
CREATE SCHEMA IF NOT EXISTS university_cms;

-- Use schema-qualified table names
SET search_path TO university_cms;

-- Schedules table
CREATE TABLE IF NOT EXISTS schedules (
    schedule_id BIGSERIAL PRIMARY KEY,
    owner_id BIGINT,
    local_date DATE NOT NULL
);

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
    course_id BIGSERIAL PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL UNIQUE,
    course_description TEXT
);

-- Groups table
CREATE TABLE IF NOT EXISTS groups (
    group_id BIGSERIAL PRIMARY KEY,
    group_name VARCHAR(5) NOT NULL UNIQUE
);

-- Unified Users table for SINGLE_TABLE inheritance
CREATE TABLE IF NOT EXISTS users (
    user_id BIGSERIAL PRIMARY KEY,
    role VARCHAR(20), -- Discriminator: 'ADMIN', 'TEACHER', 'STUDENT'
    full_name VARCHAR(255) NOT NULL,
    alias VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,

    -- Student-specific fields
    major VARCHAR(50),
    academic_year INT,
    group_id BIGINT,

    -- Teacher/Student-specific fields
    schedule_id BIGINT,

    -- Foreign key constraints
    CONSTRAINT fk_users_schedule
        FOREIGN KEY (schedule_id) REFERENCES schedules(schedule_id) ON DELETE SET NULL,
    CONSTRAINT fk_users_group
        FOREIGN KEY (group_id) REFERENCES groups(group_id) ON DELETE SET NULL
);

-- Timeslots table
CREATE TABLE IF NOT EXISTS timeslots (
    timeslot_id BIGSERIAL PRIMARY KEY,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    activity VARCHAR(50) NOT NULL,
    room VARCHAR(50) NOT NULL
);

-- Users-Courses join table
CREATE TABLE IF NOT EXISTS users_courses (
    user_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, course_id),
    CONSTRAINT fk_users_courses_user
        FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_users_courses_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS schedules_timeslots (
    schedule_id BIGINT NOT NULL,
    timeslot_id BIGINT NOT NULL,
    PRIMARY KEY (schedule_id, timeslot_id),
    CONSTRAINT fk_schedules_timeslots_schedule
        FOREIGN KEY (schedule_id) REFERENCES schedules(schedule_id) ON DELETE CASCADE,
    CONSTRAINT fk_schedules_timeslots_timeslot
        FOREIGN KEY (timeslot_id) REFERENCES timeslots(timeslot_id) ON DELETE CASCADE
);