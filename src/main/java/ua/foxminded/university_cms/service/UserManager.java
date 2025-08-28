package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

public interface UserManager {

    UserDto create(@NotNull UserDto dto);

    UserDto findById(@NotNull Long id);

    List<UserDto> findAllByRole(@NotNull String role);

    UserDto findByAlias(@NotNull String alias);

    List<UserDto> findByKeyFieldsContaining(@NotNull String query) throws SQLException;

    List<UserDto> findAll();

    UserDto update(@NotNull Long id, @NotNull UserDto dto);

    void remove(@NotNull Long id);

    List<UserDto> findByGroup(@NotNull Long groupId);

    void changeRole(@NotNull Long id, @NotNull String role) throws SQLException;

    void updateEnrollments(Long userId, Long groupId, Set<Long> courseIds);
}