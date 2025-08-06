package ua.foxminded.university_cms.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.GroupRepository;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.service.mapper.GroupMapper;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GroupServiceTest {

    @Mock
    private GroupRepository groupRepository;

    @Mock
    private GroupMapper groupMapper;

    @InjectMocks
    private GroupService groupService;

    @Test
    void shouldCreateGroup() {
        GroupDto inputDto = GroupDto.builder().name("CS-101").build();
        Group entity = new Group(null, "CS-101");
        Group savedEntity = new Group(1L, "CS-101");
        GroupDto expectedDto = GroupDto.builder().id(1L).name("CS-101").build();

        when(groupMapper.toEntity(inputDto)).thenReturn(entity);
        when(groupRepository.save(entity)).thenReturn(savedEntity);
        when(groupMapper.toDto(savedEntity)).thenReturn(expectedDto);

        GroupDto result = groupService.create(inputDto);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("CS-101");
    }

    @Test
    void shouldFindById() {
        Group entity = new Group(1L, "CS-101");
        GroupDto expectedDto = GroupDto.builder().id(1L).name("CS-101").build();

        when(groupRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(groupMapper.toDto(entity)).thenReturn(expectedDto);

        GroupDto result = groupService.findById(1L);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("CS-101");
    }
}