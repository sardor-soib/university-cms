package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

public interface CourseManager {

    boolean isExist(@NotNull Long id);

    CourseDto create(@NotNull CourseDto courseDto);

    CourseDto findById(@NotNull Long id);

    List<CourseDto> findByName(@NotNull String name);

    List<CourseDto> findAll();

    CourseDto update(@NotNull Long id, @NotNull CourseDto courseDto);

    void remove(@NotNull Long id);

    List<CourseDto> getCoursesByUser(Long userId);
}
