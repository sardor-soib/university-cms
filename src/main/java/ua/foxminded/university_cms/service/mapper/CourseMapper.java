package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    CourseDto toDto(@NotNull Course course);

    @Mapping(target = "users", ignore = true)
    Course toEntity(@NotNull CourseDto courseDto);

    List<CourseDto> toDtoList(@NotNull List<Course> courses);

    List<Course> toEntityList(@NotNull List<CourseDto> dtos);

    Set<CourseDto> toDtoSet(@NotNull Set<Course> courses);

    Set<Course> toEntitySet(@NotNull Set<CourseDto> dtos);
}

