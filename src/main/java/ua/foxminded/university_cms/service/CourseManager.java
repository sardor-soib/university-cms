package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;
import java.util.Optional;

public interface CourseManager {

    boolean isExist(Long id);

    CourseDto create(CourseDto courseDto);

    CourseDto findById(Long id);

    List<CourseDto> findByName(String name);

    List<CourseDto> findAll();

    CourseDto update(Long id, CourseDto courseDto);

    void remove(Long id);
}
