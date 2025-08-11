package ua.foxminded.university_cms.service.impl;

import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.service.mapper.UserMapper;

import java.util.List;

public abstract class AbstractUserService<E extends User, D> implements UserManager<D> {

    protected final UserRepository<E> userRepository;
    protected final String userType;
    protected final UserMapper<E, D> userMapper;

    protected AbstractUserService(UserRepository<E> userRepository, UserMapper<E, D> userMapper, String userType) {
        this.userRepository = userRepository;
        this.userType = userType;
        this.userMapper = userMapper;
    }

    @Override
    public D create(D dto) {
        E entity = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(entity));
    }

    @Override
    public D findById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto)
                .orElseThrow(() -> new RuntimeException(String.format("%s with ID %d not found", userType, id)));
    }

    @Override
    public D findByAlias(String alias) {
        return userRepository.findByAlias(alias)
                .map(userMapper::toDto)
                .orElseThrow(() -> new RuntimeException(String.format("%s with alias '%s' not found", userType, alias)));
    }

    @Override
    public D findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toDto)
                .orElseThrow(() -> new RuntimeException(String.format("%s with email '%s' not found", userType, email)));
    }

    @Override
    public List<D> findAll() {
        return userMapper.toDtoList(userRepository.findAll());
    }

    @Override
    public D update(Long id, D dto) {
        E entity = userMapper.toEntity(dto);
        entity.setId(id);
        return userMapper.toDto(userRepository.save(entity));
    }

    @Override
    public void remove(Long id) {
        userRepository.deleteById(id);
    }

    public String getUserRole() {
        return userType;
    }
}