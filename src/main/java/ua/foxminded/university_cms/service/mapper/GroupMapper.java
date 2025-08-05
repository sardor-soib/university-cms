package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.web.dto.GroupDto;

@Component
public class GroupMapper implements EntityDtoMapper<Group, GroupDto> {

    @Override
    public GroupDto toDto(Group entity) {
        return GroupDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .students(entity.getStudents())
                .build();
    }

    @Override
    public Group toEntity(GroupDto dto) {
        Group group = new Group();
        group.setId(dto.id());
        group.setName(dto.name());
        group.setStudents(dto.students());
        return group;
    }
}
