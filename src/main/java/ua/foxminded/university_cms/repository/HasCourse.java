package ua.foxminded.university_cms.repository;

import ua.foxminded.university_cms.repository.entity.Course;

import java.util.Set;

public interface HasCourse {
    Set<Course> getCourses();
}
