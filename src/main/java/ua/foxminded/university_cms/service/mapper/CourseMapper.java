package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseDto toDto(Course course);
    Course toEntity(CourseDto courseDto);
    List<CourseDto> toDtoList(List<Course> courses);
    List<Course> toEntityList(List<CourseDto> dtos);
}

