package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.CourseRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.service.exception.ResourceAlreadyExistsException;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements CourseManager {

    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Autowired
    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public boolean isExist(@NotNull Long id) {
        logger.info("Checking if course with ID {} exists", id);
        return courseRepository.existsById(id);
    }

    @Override
    public CourseDto create(@NotNull CourseDto courseDto) {
        logger.info("Creating course {}", courseDto);
        if (courseDto.id() != null && courseRepository.existsById(courseDto.id())) {
            throw new ResourceAlreadyExistsException("Course with id already exists: " + courseDto.id());
        }
        return courseMapper.toDto(courseRepository.save(courseMapper.toEntity(courseDto)));
    }

    @Override
    public CourseDto findById(@NotNull Long id) {
        logger.info("Getting course by Id {}", id);
        Optional<Course> course = courseRepository.findById(id);
        return course.map(courseMapper::toDto).orElse(CourseDto.builder().build());
    }

    @Override
    public List<CourseDto> findByName(@NotNull String name) throws ServiceException {
        try {
            logger.info("Finding courses by name containing: {}", name);
            Optional<List<Course>> courses = courseRepository.findByNameContainingIgnoreCase(name);
            return courses.map(courseMapper::toDtoList).orElseGet(List::of);
        } catch (SQLException e) {
            throw new ServiceException("Error occurred while accessing the database", e);
        }
    }

    @Override
    public List<CourseDto> getCoursesByUser(Long userId) {
        logger.info("Retrieving courses for user with ID {}", userId);
        return courseMapper.toDtoList(courseRepository.findByUsers_Id(userId));
    }

    @Override
    public List<CourseDto> findAll() {
        logger.info("Retrieving all courses");
        return courseMapper.toDtoList(courseRepository.findAll());
    }

    @Override
    public CourseDto update(@NotNull Long id, @NotNull CourseDto courseDto) {
        if (!isExist(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        Course course = courseMapper.toEntity(courseDto);
        course.setId(id);
        return courseMapper.toDto(courseRepository.save(course));
    }

    @Override
    public void remove(@NotNull Long id) {
        logger.info("Removing course with ID {}", id);
        if (!isExist(id)) {
            throw new ResourceNotFoundException(String.format("Course with id: %d not found", id));
        }
        courseRepository.deleteById(id);
    }
}
