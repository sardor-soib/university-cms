package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.StudentRepository;
import ua.foxminded.university_cms.repository.TeacherRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.HashSet;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private TeacherRepository teacherRepository;

    @Mock
    private CourseMapper courseMapper;

    private EnrollmentService enrollmentService;

    private UserDto userDto;
    private CourseDto courseDto;
    private Student student;
    private Teacher teacher;
    private Course course;

    @BeforeEach
    void setUp() {
        enrollmentService = new EnrollmentService(studentRepository, teacherRepository, courseMapper);

        userDto = UserDto.builder().id(1L).fullName("John Doe").build();
        courseDto = CourseDto.builder().id(1L).name("Math").description("Mathematics").build();

        student = new Student();
        student.setId(1L);
        student.setCourses(new HashSet<>());

        teacher = new Teacher();
        teacher.setId(1L);
        teacher.setCourses(new HashSet<>());

        course = new Course();
        course.setId(1L);
        course.setName("Math");
    }

    @Test
    void shouldReturnTrueWhenStudentIsEnrolledToCourse() throws ServiceException {
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        boolean result = enrollmentService.isEnrolledToCourse(userDto, courseDto);

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenTeacherIsNotEnrolledToCourse() throws ServiceException {
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        boolean result = enrollmentService.isEnrolledToCourse(userDto, courseDto);

        assertFalse(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());
        when(teacherRepository.findById(1L)).thenReturn(Optional.empty());

        ServiceException exception = assertThrows(ServiceException.class,
                () -> enrollmentService.isEnrolledToCourse(userDto, courseDto));

        assertEquals("User not found with ID: 1", exception.getMessage());
    }

    @Test
    void shouldEnrollStudentToCourse() throws ServiceException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        enrollmentService.enrollToCourse(userDto, courseDto);

        assertTrue(student.getCourses().contains(course));
        verify(studentRepository).save(student);
    }


    @Test
    void shouldNotEnrollWhenAlreadyEnrolled() throws ServiceException {
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        enrollmentService.enrollToCourse(userDto, courseDto);

        verify(studentRepository, never()).save(any());
    }


    @Test
    void shouldUnenrollTeacherFromCourse() throws ServiceException {
        teacher.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        enrollmentService.unenrollFromCourse(userDto, courseDto);

        assertFalse(teacher.getCourses().contains(course));
        verify(teacherRepository).save(teacher);
    }

    @Test
    void shouldNotUnenrollWhenNotEnrolled() throws ServiceException {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        enrollmentService.unenrollFromCourse(userDto, courseDto);

        verify(studentRepository, never()).save(any());
    }


}