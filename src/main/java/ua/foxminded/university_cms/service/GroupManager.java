package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;

public interface GroupManager {

    boolean isExist(Long id);

    GroupDto create(GroupDto groupDto);

    GroupDto findById(Long id);

    List<GroupDto> findByName(String name);

    List<GroupDto> findByStudentCount(Integer count);

    List<GroupDto> findAll();

    GroupDto update(Long id, GroupDto groupDto);

    void remove(Long id);
}
