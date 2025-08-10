package ua.foxminded.university_cms.service.impl;

import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.UserManager;

import java.util.List;
import java.util.function.Function;

public abstract class AbstractUserService<E extends User, D> implements UserManager<D> {
    
    protected final UserRepository<E> userRepository;
    protected final Function<E, D> toDto;
    protected final Function<D, E> toEntity;
    protected final Function<List<E>, List<D>> toDtoList;
    protected final String userType;

    protected AbstractUserService(UserRepository<E> userRepository,
                                  Function<E, D> toDto,
                                  Function<D, E> toEntity,
                                  Function<List<E>, List<D>> toDtoList,
                                  String userType) {
        this.userRepository = userRepository;
        this.toDto = toDto;
        this.toEntity = toEntity;
        this.toDtoList = toDtoList;
        this.userType = userType;
    }

    @Override
    public D create(D dto) {
        E entity = toEntity.apply(dto);
        return toDto.apply(userRepository.save(entity));
    }

    @Override
    public D findById(Long id) {
        return userRepository.findById(id)
            .map(toDto)
            .orElseThrow(() -> new RuntimeException(String.format("%s with ID %d not found", userType, id)));
    }

    @Override
    public D findByAlias(String alias) {
        return userRepository.findByAlias(alias)
            .map(toDto)
            .orElseThrow(() -> new RuntimeException(String.format("%s with alias '%s' not found", userType, alias)));
    }

    @Override
    public D findByEmail(String email) {
        return userRepository.findByEmail(email)
            .map(toDto)
            .orElseThrow(() -> new RuntimeException(String.format("%s with email '%s' not found", userType, email)));
    }

    @Override
    public List<D> findAll() {
        return toDtoList.apply(userRepository.findAll());
    }

    @Override
    public D update(Long id, D dto) {
        E entity = toEntity.apply(dto);
        entity.setId(id);
        return toDto.apply(userRepository.save(entity));
    }

    @Override
    public void remove(Long id) {
        userRepository.deleteById(id);
    }

    public String getUserRole() {
        return userType;
    }
}