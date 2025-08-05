package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

public interface CourseManager {

    boolean isExist(Long id);

    CourseDto create(CourseDto courseDto);

    CourseDto findById(Long id);

    List<CourseDto> findByName(String name);

    List<CourseDto> findAll();

    CourseDto update(Long id, CourseDto courseDto);

    void remove(Long id);
}
