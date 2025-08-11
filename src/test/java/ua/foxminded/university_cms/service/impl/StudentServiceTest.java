package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.StudentMapper;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private UserRepository<Student> userRepository;

    @Mock
    private StudentMapper studentMapper;

    @Mock
    private CourseMapper courseMapper;

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService(userRepository, studentMapper, courseMapper);
    }

    @Test
    void getCoursId_ShouldReturnCourseIds_WhenStudentExists() {
        // Given
        Long studentId = 1L;
        Set<Long> expectedCourseIds = Set.of(101L, 102L, 103L);
        StudentDto studentDto = StudentDto.builder()
                .id(studentId)
                .courses(expectedCourseIds)
                .build();

        Student student = new Student();
        when(userRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(studentMapper.toDto(student)).thenReturn(studentDto);

        // When
        Set<Long> actualCourseIds = studentService.getCoursId(studentId);

        // Then
        assertEquals(expectedCourseIds, actualCourseIds);
    }

    @Test
    void getGroupId_ShouldReturnGroupId_WhenStudentExists() {
        // Given
        Long studentId = 1L;
        Long expectedGroupId = 201L;
        StudentDto studentDto = StudentDto.builder()
                .id(studentId)
                .groupId(expectedGroupId)
                .build();

        Student student = new Student();
        when(userRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(studentMapper.toDto(student)).thenReturn(studentDto);

        // When
        Long actualGroupId = studentService.getGroupId(studentId);

        // Then
        assertEquals(expectedGroupId, actualGroupId);
    }
}