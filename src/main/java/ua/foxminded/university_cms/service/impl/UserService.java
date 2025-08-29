package ua.foxminded.university_cms.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserService implements UserManager {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @PersistenceContext
    private EntityManager entityManager;


    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDto create(@NotNull UserDto dto) {
        logger.info("Creating user {}", dto);
        User user = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public List<UserDto> findAll() {
        logger.info("Fetching all users from repository");
        List<User> users = userRepository.findAll();
        logger.info("Found {} users in the database", users.size());
        return userMapper.toDtoList(users);
    }

    @Override
    public List<UserDto> findAllByRole(@NotNull String role) {
        logger.info("Fetching all users from repository for role {}", role);
        List<User> users = userRepository.findAllByRole(Role.valueOf(role));
        logger.info("Found {} {}s in the database", users.size(), role);
        return userMapper.toDtoList(users);
    }

    @Override
    public UserDto update(@NotNull Long id, @NotNull UserDto dto) {
        logger.info("Updating user with id {}", id);
        if (!isExist(id)) {
            logger.info("User with id {} is not exists", id);
            throw new ResourceNotFoundException(String.format("User not found with id: %d", id));
        }
        User user = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void remove(@NotNull Long id) {
        logger.info("Removing user with id {}", id);
        if (!isExist(id)) {
            throw new ResourceNotFoundException(String.format("User not found with id: %d", id));
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto findById(@NotNull Long id) {
        logger.info("Finding user by id {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with ID %d not found".formatted(id)));
        return userMapper.toDto(user);
    }

    @Override
    public UserDto findByAlias(@NotNull String alias) {
        logger.info("Finding user by alias {}", alias);
        Optional<User> user = userRepository.findByAlias(alias);
        return user.map(userMapper::toDto).orElse(null);
    }

    @Override
    public List<UserDto> findByKeyFieldsContaining(@NotNull String query) throws ServiceException {
        try {
            logger.info("Finding users by key fields containing: {}", query);
            List<User> users = userRepository.findByKeyFieldsContainingIgnoreCase(query);
            return userMapper.toDtoList(users);
        } catch (SQLException e) {
            throw new ServiceException("Error finding users by key fields containing: " + query, e);
        }

    }

    @Override
    public List<UserDto> findByGroup(@NotNull Long groupId) {
        Group group = entityManager.getReference(Group.class, groupId);
        List<User> users = userRepository.findByGroup(group);
        return userMapper.toDtoList(users);
    }


    @Override
    public void changeRole(@NotNull Long id, @NotNull String role) throws ServiceException {
        try {
            logger.info("Changing role of user with id {} to {}", id, role);
            userRepository.changeRole(id, Role.valueOf(role));
        } catch (SQLException e) {
            throw new ServiceException("Error changing role of user with id " + id + " to " + role, e);
        }
    }

    public boolean isExist(@NotNull Long id) {
        logger.info("Checking if user exists with {}", id);
        return userRepository.existsById(id);
    }

    public void updateEnrollments(Long userId, Long groupId, Set<Long> courseIds) {
        logger.info("Updating enrollments for user ID: {}, Group ID: {}, Course IDs: {}", userId, groupId, courseIds);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with ID %d not found".formatted(userId)));

        // Handle group assignment
        if (groupId != null) {
            Group group = entityManager.getReference(Group.class, groupId);
            user.setGroup(group);
        } else {
            user.setGroup(null);
        }

        // Handle course enrollments
        user.getCourses().clear();
        if (courseIds != null) {
            for (Long courseId : courseIds) {
                Course course = entityManager.getReference(Course.class, courseId);
                user.getCourses().add(course);
            }
        }
    }
}
