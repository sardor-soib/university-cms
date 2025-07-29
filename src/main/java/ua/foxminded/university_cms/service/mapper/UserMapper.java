package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.repository.entity.UserFactory;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.UserDto;

public interface UserMapper<E extends User, D extends UserDto> extends EntityDtoMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);

    default <B extends UserDto.Builder<B>> B fillUserDto(User user, B builder) {
        return builder
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .alias(user.getAlias())
                .email(user.getEmail())
                .role(user.getRole().name());
    }

    default User fillUserEntity(UserDto dto) {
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
