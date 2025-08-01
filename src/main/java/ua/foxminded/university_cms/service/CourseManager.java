package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;
import java.util.Optional;

public interface CourseManager {

    boolean isExist(CourseDto courseDto);

    public Optional<Course> findById(CourseDto courseDto);

    Optional<List<CourseDto>> findByName(CourseDto courseDto);

    CourseDto save(CourseDto courseDto);

    void remove(CourseDto courseDto);
}
