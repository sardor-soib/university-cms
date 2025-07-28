package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.repository.entity.UserFactory;
import ua.foxminded.university_cms.web.dto.UserDto;

public abstract class UserMapper {

    protected <B extends UserDto.Builder<B>> B fillUserDto(User user, B builder) {
        return builder
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .alias(user.getAlias())
                .email(user.getEmail())
                .role(user.getRole().name());
    }

    protected User fillUserEntity (UserDto dto) {
        User user = UserFactory.getUser(Role.valueOf(dto.getRole()));
        user.setId(dto.getId());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setAlias(dto.getAlias());
        user.setEmail(dto.getEmail());
        user.setRole(Role.valueOf(dto.getRole()));
        return user;
    }
}
