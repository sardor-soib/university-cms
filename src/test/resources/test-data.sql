-- Test data for repository tests

-- Groups for testing (insert first due to foreign key)
INSERT INTO groups (group_id, group_name) VALUES 
(1, 'GX-01'),
(2, 'GY-02'),
(3, 'GZ-03');

-- Users for testing (password is 'password' hashed with BCrypt)
INSERT INTO users (user_id, full_name, email, alias, password_hash, role, group_id) VALUES 
(1, 'Test User One', 'user1@test.com', 'testuser1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFVMLVZqpjBKt7wR3MfkkbG', 'STUDENT', 1),
(2, 'Test User Two', 'user2@test.com', 'testuser2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFVMLVZqpjBKt7wR3MfkkbG', 'STUDENT', 2),
(3, 'Test User Three', 'user3@test.com', 'testuser3', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFVMLVZqpjBKt7wR3MfkkbG', 'STUDENT', 2),
(4, 'Admin User', 'admin@test.com', 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iYqiSfFVMLVZqpjBKt7wR3MfkkbG', 'ADMIN', NULL);

-- Courses for testing
INSERT INTO courses (course_id, course_name, course_description) VALUES 
(1, 'Test Course', 'Test Description'),
(2, 'Course A', 'Course A Description'),
(3, 'Course B', 'Course B Description');