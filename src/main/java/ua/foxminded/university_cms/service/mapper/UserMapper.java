package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

public class UserMapper implements EntityDtoMapper<User, UserDto> {


    @Override
    public UserDto toDto(User entity) {
        return UserDto.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .alias(entity.getAlias())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .role(entity.getRole().name())
                .build();
    }

    @Override
    public User toEntity(UserDto dto) {
        return null;
    }

    @Override
    public List<UserDto> toDtoList(List<User> entities) {
        return EntityDtoMapper.super.toDtoList(entities);
    }

    @Override
    public List<User> toEntityList(List<UserDto> dtos) {
        return EntityDtoMapper.super.toEntityList(dtos);
    }
}
