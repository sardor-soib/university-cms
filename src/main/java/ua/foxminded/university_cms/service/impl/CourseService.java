package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.CourseRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.service.CourseManager;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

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
    public boolean isExist(CourseDto courseDto) {
        logger.trace("Checking if course with ID {} exists", courseDto.id());
        return courseRepository.existsById(courseDto.id());
    }

    public Optional<Course> findById(CourseDto courseDto) {
        return courseRepository.findById(courseDto.id());
    }

    @Override
    public Optional<List<CourseDto>> findByName(CourseDto courseDto) {
        logger.trace("Finding courses by name {}", courseDto.name());
        return courseRepository.findByName(courseDto.name())
                .map(courseMapper::toDtoList);
    }

    @Override
    public CourseDto save(CourseDto courseDto) {
        logger.trace("Saving course {}", courseDto);
        Course course = courseMapper.toEntity(courseDto);
        return courseMapper.toDto(courseRepository.save(course));
    }

    @Override
    public void remove(CourseDto courseDto) {
        logger.trace("Removing course with ID {}", courseDto.id());
        courseRepository.deleteById(courseDto.id());
    }
}
