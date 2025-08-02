package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.GroupRepository;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.service.mapper.GroupMapper;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Optional;

public class GroupService implements GroupManager {

    private static final Logger logger = LoggerFactory.getLogger(GroupService.class);

    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    @Autowired
    public GroupService(GroupRepository groupRepository, GroupMapper groupMapper) {
        this.groupRepository = groupRepository;
        this.groupMapper = groupMapper;
    }

    public boolean isExist(GroupDto groupDto) {
        logger.info("Checking if group with ID {} exists", groupDto.id());
        return groupRepository.existsById(groupDto.id());
    }

    @Override
    public Optional<List<GroupDto>> findByName(GroupDto groupDto) {
        logger.info("Finding group by name {}", groupDto.name());
        return groupRepository.findByName(groupDto.name()).map(groupMapper::toDtoList);
    }

    @Override
    public Optional<List<GroupDto>> findByStudentCount(Integer count) {
        logger.info("Finding groups by student count {}", count);
        return groupRepository.findByStudentCount(count).map(groupMapper::toDtoList);
    }
}
