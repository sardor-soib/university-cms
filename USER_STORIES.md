# University CMS - User Stories

## Authentication

**US-001: User Login**
As a user, I want to log in with my credentials so that I can access the system.

*Acceptance Criteria:*

- Given I have valid credentials, when I enter username and password, then I am logged in
- Given I have invalid credentials, when I try to log in, then I see an error message

## Student User Stories

**US-002: View My Schedule**
As a student, I want to view my schedule so that I know when and where my classes are.

*Acceptance Criteria:*

- Given I am logged in as a student, when I access my schedule, then I see my timeslots sorted by time
- Given I have no schedule, when I access my schedule, then I see an empty schedule message

**US-003: View My Courses**
As a student, I want to see my enrolled courses so that I know what I'm studying.

*Acceptance Criteria:*

- Given I am enrolled in courses, when I view my courses, then I see a list of my courses
- Given I am not enrolled in any courses, when I view my courses, then I see an empty list

## Teacher User Stories

**US-004: View My Teaching Schedule**
As a teacher, I want to view my teaching schedule so that I know when and where I need to teach.

*Acceptance Criteria:*

- Given I am assigned to teach, when I view my schedule, then I see my teaching timeslots
- Given I have no teaching assignments, when I view my schedule, then I see an empty schedule

**US-005: View My Courses**
As a teacher, I want to see courses I'm teaching so that I can manage my teaching load.

*Acceptance Criteria:*

- Given I am assigned to courses, when I view my courses, then I see courses I'm teaching

## Admin User Stories

**US-006: Manage Users**
As an admin, I want to create, update, and delete users so that I can manage system access.

*Acceptance Criteria:*

- Given I am an admin, when I create a user, then the user is saved with a hashed password
- Given I am an admin, when I update a user, then the changes are saved
- Given I am an admin, when I delete a user, then the user is removed from the system

**US-007: Manage Schedules**
As an admin, I want to create and manage schedules so that users have their timetables.

*Acceptance Criteria:*

- Given I am an admin, when I create a schedule, then it's assigned to the specified user
- Given I am an admin, when I add timeslots, then they are automatically sorted by time

**US-008: Manage Courses**
As an admin, I want to manage courses so that the curriculum is up to date.

*Acceptance Criteria:*

- Given I am an admin, when I create a course, then it's available for enrollment
- Given I am an admin, when I update a course, then changes are reflected system-wide

**US-009: Manage Groups**
As an admin, I want to organize students into groups so that they can be managed collectively.

*Acceptance Criteria:*

- Given I am an admin, when I create a group, then students can be assigned to it
- Given I am an admin, when I view a group, then I see all students in that group

## Staff User Stories

**US-010: Manage Enrollments**
As a staff member, I want to enroll students in courses and groups so that they have proper assignments.

*Acceptance Criteria:*

- Given I am a staff member, when I enroll a student in a course, then the enrollment is saved
- Given I am a staff member, when I assign a student to a group, then the assignment is saved

**US-011: View All Schedules**
As a staff member, I want to view all schedules so that I can coordinate university activities.

*Acceptance Criteria:*

- Given I am a staff member, when I access schedules, then I see all user schedules
- Given I am a staff member, when I filter schedules, then I see filtered results

## System Requirements

**US-012: Password Security**
As a system, I want to hash all passwords so that user credentials are secure.

**US-013: Role-Based Access**
As a system, I want to enforce role-based permissions so that users only access authorized features.

**US-014: Auto-Sorted Timeslots**
As a system, I want to automatically sort timeslots by start time so that schedules are chronologically ordered.