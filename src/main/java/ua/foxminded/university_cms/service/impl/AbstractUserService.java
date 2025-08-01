package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.UserService;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.Optional;

public abstract class AbstractUserService<E extends User, D extends UserDto> implements UserService<E, D> {

    private final UserRepository<E> userRepository;
    private final UserMapper<E, D> userMapper;

    @Autowired
    protected AbstractUserService(UserRepository<E> userRepository, UserMapper<E, D> userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public boolean isExist(D dto) {
        return userRepository.existsByAliasAndEmail(dto.getAlias(), dto.getEmail());
    }

    @Override
    public Optional<D> getById(D dto) {
        return userRepository.findById(dto.getId()).map(userMapper::toDto);
    }

    @Override
    public Optional<D> getByAlias(D dto) {
        return userRepository.findByAlias(dto.getAlias()).map(userMapper::toDto);
    }

    @Override
    public Optional<D> getByEmail(D dto) {
        return userRepository.findByEmail(dto.getEmail()).map(userMapper::toDto);
    }

    @Override
    public D save(D dto) {
        E user = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void delete(D dto) {
        userRepository.delete(userMapper.toEntity(dto));
    }

    @Override
    public List<D> getAll() {
        return userRepository.findAll().stream().map(userMapper::toDto).toList();
    }
}
