package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.CourseDto;

public interface EnrollmentManager {
    
    boolean isEnrolledToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType);
    void enrollToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType);
    void unenrollFromCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType);
}