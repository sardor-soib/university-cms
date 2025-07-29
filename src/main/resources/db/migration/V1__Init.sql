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

-- Admins table
CREATE TABLE IF NOT EXISTS admins (
    admin_id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    alias VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL
);

-- Students table
CREATE TABLE IF NOT EXISTS students (
    student_id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    alias VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    major VARCHAR(50),
    year INT,
    schedule_id BIGINT,
    CONSTRAINT fk_students_schedule
        FOREIGN KEY (schedule_id) REFERENCES schedules(schedule_id)
);

-- Teachers table
CREATE TABLE IF NOT EXISTS teachers (
    teacher_id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    alias VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    schedule_id BIGINT,
    CONSTRAINT fk_teachers_schedule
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

-- Students-Courses join table
CREATE TABLE IF NOT EXISTS students_courses (
    student_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT fk_students_courses_student
        FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_students_courses_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- Teachers-Courses join table
CREATE TABLE IF NOT EXISTS teachers_courses (
    teacher_id BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    PRIMARY KEY (teacher_id, course_id),
    CONSTRAINT fk_teachers_courses_teacher
        FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id) ON DELETE CASCADE,
    CONSTRAINT fk_teachers_courses_course
        FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);