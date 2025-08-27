package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.GroupDto;
import ua.foxminded.university_cms.web.dto.UserDto;

public interface EnrollmentManager {

    boolean isEnrollable(@NotNull UserDto userDto);

    boolean isEnrolledToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto);

    void enrollToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto);

    void unenrollFromCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto);

    boolean isAssignedToGroup(@NotNull Long id, @NotNull GroupDto groupDto);

    void assignToGroup(@NotNull Long id, @NotNull GroupDto groupDto);

    void unassignFromGroup(@NotNull Long id, @NotNull GroupDto groupDto);
}