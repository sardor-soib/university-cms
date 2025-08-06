INSERT INTO groups (group_id, group_name) VALUES (1, 'Group1'), (2, 'Group2'), (3, 'EmptyGroup');
INSERT INTO students (user_id, first_name, last_name, email, group_id) VALUES 
(1, 'John', 'Doe', 'john@test.com', 1),
(2, 'Jane', 'Smith', 'jane@test.com', 1),
(3, 'Bob', 'Wilson', 'bob@test.com', 2),
(4, 'Alice', 'Brown', 'alice@test.com', NULL);