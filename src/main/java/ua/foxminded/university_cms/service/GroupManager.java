package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Optional;

public interface GroupManager {

    Optional<List<GroupDto>> findByName(GroupDto groupDto);

    Optional<List<GroupDto>> findByStudentCount(Integer count);

}
