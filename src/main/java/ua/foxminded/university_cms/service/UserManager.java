package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

public interface UserManager {

    UserDto create(@NotNull UserDto dto);

    UserDto findById(@NotNull Long id);

    List<UserDto> findAllByRole(@NotNull String role);

    List<UserDto> findByKeyFieldsContaining(@NotNull String query);

    List<UserDto> findAll();

    UserDto update(@NotNull Long id, @NotNull UserDto dto);

    void remove(@NotNull Long id);

    void changeRole(@NotNull Long id, @NotNull String role);
}