package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.CourseRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.service.exception.ResourceAlreadyExistsException;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseMapper courseMapper;

    @InjectMocks
    private CourseService courseService;

    private Course testCourse;
    private CourseDto testCourseDto;

    @BeforeEach
    void setUp() {
        testCourse = new Course(1L, "Math 101", "Introduction to Mathematics");
        testCourseDto = CourseDto.builder()
                .id(1L)
                .name("Math 101")
                .description("Introduction to Mathematics")
                .build();
    }

    @Test
    void create_shouldSaveAndReturnCourseDto() {
        when(courseRepository.save(any(Course.class))).thenReturn(testCourse);
        when(courseMapper.toEntity(testCourseDto)).thenReturn(testCourse);
        when(courseMapper.toDto(testCourse)).thenReturn(testCourseDto);

        CourseDto result = courseService.create(testCourseDto);

        assertThat(result).isEqualTo(testCourseDto);
        verify(courseRepository).save(testCourse);
    }

    @Test
    void create_shouldThrowWhenCourseExists() {
        when(courseRepository.existsById(1L)).thenReturn(true);

        assertThatThrownBy(() -> courseService.create(testCourseDto))
                .isInstanceOf(ResourceAlreadyExistsException.class)
                .hasMessageContaining("Course with id already exists:");
    }

    @Test
    void findById_shouldReturnCourseDto() {
        when(courseRepository.findById(1L)).thenReturn(Optional.of(testCourse));
        when(courseMapper.toDto(testCourse)).thenReturn(testCourseDto);

        CourseDto result = courseService.findById(1L);

        assertThat(result).isEqualTo(testCourseDto);
    }

    @Test
    void findById_shouldReturnEmptyDtoWhenNotFound() {
        when(courseRepository.findById(999L)).thenReturn(Optional.empty());

        CourseDto result = courseService.findById(999L);

        assertThat(result).isNotNull();
        assertThat(result.id()).isNull();
    }

    @Test
    void findAll_shouldReturnListOfCourseDtos() {
        when(courseRepository.findAll()).thenReturn(List.of(testCourse));
        when(courseMapper.toDtoList(List.of(testCourse))).thenReturn(List.of(testCourseDto));

        List<CourseDto> results = courseService.findAll();

        assertThat(results).hasSize(1);
        assertThat(results.get(0)).isEqualTo(testCourseDto);
    }

    @Test
    void update_shouldUpdateExistingCourse() {
        when(courseRepository.existsById(1L)).thenReturn(true);
        when(courseMapper.toEntity(testCourseDto)).thenReturn(testCourse);
        when(courseRepository.save(testCourse)).thenReturn(testCourse);
        when(courseMapper.toDto(testCourse)).thenReturn(testCourseDto);

        CourseDto result = courseService.update(1L, testCourseDto);

        assertThat(result).isEqualTo(testCourseDto);
        verify(courseRepository).save(testCourse);
    }

    @Test
    void update_shouldThrowWhenCourseNotFound() {
        when(courseRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> courseService.update(999L, testCourseDto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Course not found with id:");
    }

    @Test
    void remove_shouldDeleteCourse() {
        when(courseRepository.existsById(1L)).thenReturn(true);

        courseService.remove(1L);

        verify(courseRepository).deleteById(1L);
    }

    @Test
    void remove_shouldThrowWhenCourseNotFound() {
        when(courseRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> courseService.remove(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Course with id: 999 not found");
    }

    @Test
    void isExist_shouldReturnTrueWhenCourseExists() {
        when(courseRepository.existsById(1L)).thenReturn(true);

        boolean exists = courseService.isExist(1L);

        assertThat(exists).isTrue();
    }

    @Test
    void isExist_shouldReturnFalseWhenCourseDoesNotExist() {
        when(courseRepository.existsById(999L)).thenReturn(false);

        boolean exists = courseService.isExist(999L);

        assertThat(exists).isFalse();
    }
}
