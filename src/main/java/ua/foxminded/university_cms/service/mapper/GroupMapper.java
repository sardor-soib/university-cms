package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    GroupDto toDto(@NotNull Group group);

    @Mapping(target = "users", ignore = true)
    Group toEntity(@NotNull GroupDto dto);

    List<GroupDto> toDtoList(@NotNull List<Group> groups);

    List<Group> toEntityList(@NotNull List<GroupDto> dtos);
}
