package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.GroupRepository;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.service.exception.ResourceAlreadyExistsException;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.GroupMapper;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Optional;

@Service
public class GroupService implements GroupManager {

    private static final Logger logger = LoggerFactory.getLogger(GroupService.class);

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    @Autowired
    public GroupService(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }

    @Override
    public boolean isExist(@NotNull Long id) {
        logger.info("Checking if group with ID {} exists", id);
        return groupRepository.existsById(id);
    }

    @Override
    public GroupDto create(@NotNull GroupDto groupDto) {
        logger.info("Creating group {}", groupDto);
        if (groupDto.id() != null && groupRepository.existsById(groupDto.id())) {
            throw new ResourceAlreadyExistsException("Group with id already exists: " + groupDto.id());
        }
        return groupMapper.toDto(groupRepository.save(groupMapper.toEntity(groupDto)));
    }

    @Override
    public GroupDto findById(@NotNull Long id) {
        logger.info("Getting group by Id {}", id);
        Optional<Group> group = groupRepository.findById(id);
        return group.map(groupMapper::toDto).orElse(GroupDto.builder().build());
    }

    @Override
    public List<GroupDto> findByNameCriteria(@NotNull String name) {
        logger.info("Finding groups by name {}", name);
        Optional<List<Group>> groups = groupRepository.findByNameContainingIgnoreCase(name);
        return groups.map(groupMapper::toDtoList)
                .orElseGet(List::of);
    }

    @Override
    public List<GroupDto> findByStudentCount(@NotNull Integer count) {
        logger.info("Finding groups by student count {}", count);
        Optional<List<Group>> groups = groupRepository.findByUserCount(count);
        return groups.map(groupMapper::toDtoList)
                .orElseGet(List::of);
    }

    @Override
    public List<GroupDto> findAll() {
        logger.info("Retrieving all groups");
        return groupMapper.toDtoList(groupRepository.findAll());
    }

    @Override
    public GroupDto update(@NotNull Long id, @NotNull GroupDto groupDto) {
        if (!isExist(id)) {
            throw new ResourceNotFoundException(String.format("Group not found with id: %d", id));
        }
        Group group = groupMapper.toEntity(groupDto);
        group.setId(id);
        return groupMapper.toDto(groupRepository.save(group));
    }

    @Override
    public void remove(@NotNull Long id) {
        logger.info("Removing group with ID {}", id);
        if (!isExist(id)) {
            throw new ResourceNotFoundException(String.format("Group with id: %d not found", id));
        }
        groupRepository.deleteById(id);
    }

    // Associates a student with a specific group for academic organization
    void addStudentToGroup(@NotNull Long groupId, @NotNull Long studentId) {
        logger.info("Adding student with ID {} to group with ID {}", studentId, groupId);
        groupRepository.addUserToGroup(groupId, studentId);
    }

    // Removes the association between a student and a group
    void removeStudentFromGroup(@NotNull Long groupId, @NotNull Long studentId) {
        logger.info("Removing student with ID {} from group with ID {}", studentId, groupId);
        groupRepository.removeUsersFromGroup(groupId, studentId);
    }
}