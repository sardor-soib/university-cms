package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

public interface UserManager {
    
    UserDto create(UserDto dto);

    UserDto findById(Long id);

    UserDto findByAlias(String alias);

    UserDto findByEmail(String email);

    List<UserDto> findAll();

    UserDto update(Long id, UserDto dto);

    void remove(Long id);

    void changeRole(Long id, String role);
}