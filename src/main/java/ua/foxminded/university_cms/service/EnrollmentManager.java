package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.CourseDto;

public interface EnrollmentManager {

    boolean isEnrolledToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String role);

    void enrollToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String role);

    void unenrollFromCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String role);

}