-- This SQL script populates the database with test data for unit tests.

SET schema to university_cms;

-- Data from UserRepositoryTest
INSERT INTO users (user_id, full_name, email, alias, password_hash, role) VALUES (100, 'Test User', 'test@example.com', 'testuser', 'password', 'STUDENT');

-- Data from CourseRepositoryTest (testCourse)
INSERT INTO courses (course_id, course_name, course_description) VALUES (100, 'Test Course', 'Description');

-- Data from GroupRepositoryTest (testGroup)
INSERT INTO groups (group_id, group_name) VALUES (100, 'TestGroup');

-- Data from ScheduleRepositoryTest (testUser and testSchedule)
INSERT INTO users (user_id, full_name, email, alias, password_hash, role) VALUES (101, 'Test User', 'testuser_schedule@example.com', 'testuser_schedule', 'password', 'STUDENT');
INSERT INTO schedules (schedule_id, owner_id, local_date) VALUES (100, 101, CURRENT_DATE);

-- Data from TimeSlotRepositoryTest (owner, testSchedule, testTimeSlot)
INSERT INTO users (user_id, full_name, email, alias, password_hash, role) VALUES (102, 'Schedule Owner', 'owner@example.com', 'scheduleowner', 'password', 'STUDENT');
INSERT INTO schedules (schedule_id, owner_id, local_date) VALUES (101, 102, CURRENT_DATE);
INSERT INTO timeslots (timeslot_id, schedule_id, start_time, end_time, activity, room) VALUES (100, 101, '09:00:00', '10:00:00', 'Lecture', 'Room 101');