package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    
    GroupDto toDto(Group group);
    
    @Mapping(target = "students", ignore = true)
    Group toEntity(GroupDto dto);
    
    List<GroupDto> toDtoList(List<Group> groups);
    List<Group> toEntityList(List<GroupDto> dtos);
}
