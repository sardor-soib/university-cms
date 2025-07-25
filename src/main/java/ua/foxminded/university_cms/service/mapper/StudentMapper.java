package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;

import java.util.List;

public class StudentMapper implements EntityDtoMapper {

    String major;

    Integer year;

    List<CourseDto> courses;


    @Override
    public Object toDto(Object entity) {
        return null;
    }

    @Override
    public Object toEntity(Object dto) {
        return null;
    }

    @Override
    public List toDtoList(List entities) {
        return EntityDtoMapper.super.toDtoList(entities);
    }

    @Override
    public List toEntityList(List dtos) {
        return EntityDtoMapper.super.toEntityList(dtos);
    }
}
