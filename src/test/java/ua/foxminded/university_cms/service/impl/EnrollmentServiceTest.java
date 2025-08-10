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
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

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

    private CourseDto courseDto;
    private Student student;
    private Teacher teacher;
    private Course course;

    @BeforeEach
    void setUp() {
        enrollmentService = new EnrollmentService(studentRepository, teacherRepository, courseMapper);

        courseDto = new CourseDto(1L, "Math", "Mathematics");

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
    void shouldReturnTrueWhenStudentIsEnrolledToCourse() {
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        boolean result = enrollmentService.isEnrolledToCourse(1L, courseDto, "student");

        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenTeacherIsNotEnrolledToCourse() {
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        boolean result = enrollmentService.isEnrolledToCourse(1L, courseDto, "teacher");

        assertFalse(result);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        when(studentRepository.findById(1L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> enrollmentService.isEnrolledToCourse(1L, courseDto, "student"));

        assertEquals("Student with ID 1 not found", exception.getMessage());
    }

    @Test
    void shouldEnrollStudentToCourse() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(courseMapper.toEntity(courseDto)).thenReturn(course);

        enrollmentService.enrollToCourse(1L, courseDto, "student");

        assertTrue(student.getCourses().contains(course));
        verify(studentRepository).save(student);
    }


    @Test
    void shouldNotEnrollWhenAlreadyEnrolled() {
        student.getCourses().add(course);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        enrollmentService.enrollToCourse(1L, courseDto, "student");

        verify(studentRepository, never()).save(any());
    }


    @Test
    void shouldUnenrollTeacherFromCourse() {
        teacher.getCourses().add(course);
        when(teacherRepository.findById(1L)).thenReturn(Optional.of(teacher));

        enrollmentService.unenrollFromCourse(1L, courseDto, "teacher");

        assertFalse(teacher.getCourses().contains(course));
        verify(teacherRepository).save(teacher);
    }

    @Test
    void shouldNotUnenrollWhenNotEnrolled() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        enrollmentService.unenrollFromCourse(1L, courseDto, "student");

        verify(studentRepository, never()).save(any());
    }


}