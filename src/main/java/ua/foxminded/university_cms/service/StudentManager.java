package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.StudentDto;

public interface StudentManager {

    boolean isEnrolledToCourse(StudentDto studentDto, CourseDto courseDto) throws ServiceException;

    void enrollToCourse(StudentDto studentDto, CourseDto courseDto) throws ServiceException;

    void unenrollFromCourse(StudentDto studentDto, CourseDto courseDto) throws ServiceException;
}
