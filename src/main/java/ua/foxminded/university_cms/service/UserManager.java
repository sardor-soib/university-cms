package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

public interface UserManager {

    UserDto create(@NotNull UserDto dto);

    UserDto findById(@NotNull Long id);

    UserDto findByAlias(@NotNull String alias);

    UserDto findByEmail(@NotNull String email);

    List<UserDto> findAll();

    UserDto update(@NotNull Long id, @NotNull UserDto dto);

    void remove(@NotNull Long id);

    void changeRole(@NotNull Long id, @NotNull String role);
}