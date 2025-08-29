package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.sql.SQLException;
import java.util.List;

public interface GroupManager {

    boolean isExist(@NotNull Long id);

    GroupDto create(@NotNull GroupDto groupDto);

    GroupDto findById(@NotNull Long id);

    List<GroupDto> findByNameCriteria(@NotNull String name);

    List<GroupDto> findByStudentCount(@NotNull Integer count) throws SQLException;

    List<GroupDto> findAll();

    GroupDto update(@NotNull Long id, @NotNull GroupDto groupDto);

    void remove(@NotNull Long id);
}
