package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

@Component
public class CourseMapper implements EntityDtoMapper<Course, CourseDto> {

    @Override
    public CourseDto toDto(Course course) {
        return CourseDto.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .build();
    }

    @Override
    public Course toEntity(CourseDto dto) {
        Course course = new Course();
        course.setId(dto.id());
        course.setName(dto.name());
        course.setDescription(dto.description());
        return course;
    }

    @Override
    public List<CourseDto> toDtoList(List<Course> entities) {
        return entities.stream()
                .map(this::toDto).toList();
    }

    @Override
    public List<Course> toEntityList(List<CourseDto> dtos) {
        return dtos.stream()
                .map(this::toEntity).toList();
    }
}

