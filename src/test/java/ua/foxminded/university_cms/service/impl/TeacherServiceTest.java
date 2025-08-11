package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.TeacherMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TeacherServiceTest {

    @Mock
    private UserRepository<Teacher> userRepository;

    @Mock
    private TeacherMapper teacherMapper;

    @Mock
    private CourseMapper courseMapper;

    private TeacherService teacherService;

    @BeforeEach
    void setUp() {
        teacherService = new TeacherService(userRepository, teacherMapper, courseMapper);
    }

    @Test
    void getCourses_ShouldReturnCourseList_WhenTeacherExists() {
        // Given
        Long teacherId = 1L;
        Course course1 = new Course();
        course1.setId(101L);
        Course course2 = new Course();
        course2.setId(102L);

        Teacher teacher = new Teacher();
        teacher.setCourses(Set.of(course1, course2));

        CourseDto courseDto1 = CourseDto.builder().id(101L).build();
        CourseDto courseDto2 = CourseDto.builder().id(102L).build();
        List<CourseDto> expectedCourses = List.of(courseDto1, courseDto2);

        when(userRepository.findById(teacherId)).thenReturn(Optional.of(teacher));
        when(courseMapper.toDtoList(anyList())).thenReturn(expectedCourses);

        // When
        List<CourseDto> actualCourses = teacherService.getCourses(teacherId);

        // Then
        assertEquals(expectedCourses, actualCourses);
        assertEquals(2, actualCourses.size());
    }

    @Test
    void getCourses_ShouldReturnEmptyList_WhenTeacherNotFound() {
        // Given
        Long teacherId = 999L;
        when(userRepository.findById(teacherId)).thenReturn(Optional.empty());

        // When
        List<CourseDto> actualCourses = teacherService.getCourses(teacherId);

        // Then
        assertTrue(actualCourses.isEmpty());
        assertEquals(Collections.emptyList(), actualCourses);
    }

    @Test
    void getCourses_ShouldReturnEmptyList_WhenTeacherHasNoCourses() {
        // Given
        Long teacherId = 1L;
        Teacher teacher = new Teacher();
        teacher.setCourses(Collections.emptySet());

        when(userRepository.findById(teacherId)).thenReturn(Optional.of(teacher));
        when(courseMapper.toDtoList(Collections.emptyList())).thenReturn(Collections.emptyList());

        // When
        List<CourseDto> actualCourses = teacherService.getCourses(teacherId);

        // Then
        assertTrue(actualCourses.isEmpty());
    }
}