SET SCHEMA university_cms;

-- Users (3 entities)
INSERT INTO users (user_id, full_name, email, alias, password_hash, role) VALUES
(1, 'User One', 'user1@example.com', 'userone', 'pass1', 'STUDENT'),
(2, 'User Two', 'user2@example.com', 'usertwo', 'pass2', 'TEACHER'),
(3, 'User Three', 'user3@example.com', 'userthree', 'pass3', 'STUDENT');

-- Groups (3 entities)
INSERT INTO groups (group_id, group_name) VALUES
(1, 'GX-01'),
(2, 'GY-02'),
(3, 'GZ-03');

-- Courses (3 entities)
INSERT INTO courses (course_id, course_name, course_description) VALUES
(1, 'Course A', 'Description A'),
(2, 'Course B', 'Description B'),
(3, 'Course C', 'Description C');

-- Schedules (3 entities)
INSERT INTO schedules (schedule_id, owner_id, local_date) VALUES
(1, 1, CURRENT_DATE),
(2, 2, CURRENT_DATE),
(3, 1, CURRENT_DATE + 1);

-- TimeSlots (3 entities)
INSERT INTO timeslots (timeslot_id, schedule_id, start_time, end_time, activity, room) VALUES
(1, 1, '09:00:00', '10:00:00', 'LECTURE', 'Room 101'),
(2, 2, '10:00:00', '11:00:00', 'LABORATORY', 'Lab 202'),
(3, 3, '11:00:00', '12:00:00', 'SEMINAR', 'Room 303');

-- Relationships (adjust as needed for tests)
-- User One (id=1) assigned to GroupX (id=1)
UPDATE users SET group_id = 1 WHERE user_id = 1;
-- User Two (id=2) assigned to GroupY (id=2)
UPDATE users SET group_id = 2 WHERE user_id = 2;
-- User Three (id=3) assigned to GroupY (id=2)
UPDATE users SET group_id = 2 WHERE user_id = 3;

-- User One (id=1) enrolled in Course A (id=1) and Course B (id=2)
INSERT INTO users_courses (user_id, course_id) VALUES (1, 1), (1, 2);
-- User Two (id=2) enrolled in Course C (id=3)
INSERT INTO users_courses (user_id, course_id) VALUES (2, 3);