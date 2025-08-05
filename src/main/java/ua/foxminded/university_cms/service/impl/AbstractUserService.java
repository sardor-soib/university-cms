package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.service.exception.ResourceAlreadyExistsException;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;
import java.util.function.Supplier;

public abstract class AbstractUserService<E extends User, D extends UserDto> implements UserManager<D> {

    private static final Logger logger = LoggerFactory.getLogger(AbstractUserService.class);
    private final UserRepository<E> userRepository;
    private final UserMapper<E, D> userMapper;
    private final Supplier<D> dtoBuilder;

    @Autowired
    protected AbstractUserService(UserRepository<E> userRepository, UserMapper<E, D> userMapper, Supplier<D> dtoBuilder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.dtoBuilder = dtoBuilder;
    }

    public boolean isExist(Long id) {
        return userRepository.existsById(id);
    }

    public D create(D dto) {
        logger.info("Creating user {}", dto);
        if (dto.getId() != null && userRepository.existsById(dto.getId())) {
            throw new ResourceAlreadyExistsException(String.format("User with ID %d already exists", dto.getId()));
        }
        E user = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public D findById(Long id) {
        logger.info("Finding user by ID {}", id);
        return userRepository.findById(id).map(userMapper::toDto).orElseGet(dtoBuilder);
    }

    @Override
    public D findByAlias(String alias) {
        logger.info("Finding user by alias {}", alias);
        return userRepository.findByAlias(alias).map(userMapper::toDto).orElseGet(dtoBuilder);
    }

    @Override
    public D findByEmail(String email) {
        logger.info("Finding user by email {}", email);
        return userRepository.findByAlias(email).map(userMapper::toDto).orElseGet(dtoBuilder);
    }

    @Override
    public List<D> findAll() {
        logger.info("Finding all users");
        return userMapper.toDtoList(userRepository.findAll());
    }

    @Override
    public D update(Long id, D dto) {
        logger.info("Updating user with ID {}", id);
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException(String.format("User with ID %d does not exist", id));
        }
        E user = userMapper.toEntity(dto);
        user.setId(id);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void remove(Long id) {
        logger.info("Removing user with ID {}", id);
        if (!isExist(id)) {
            throw new ResourceNotFoundException(String.format("User with ID %d does not exist", id));
        }
        userRepository.deleteById(id);
    }
}
