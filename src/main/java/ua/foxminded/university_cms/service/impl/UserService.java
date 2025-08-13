package ua.foxminded.university_cms.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.EnrollmentManager;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.List;

@Service
public class UserService implements UserManager, EnrollmentManager {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final CourseMapper courseMapper;

    @PersistenceContext
    private EntityManager entityManager;


    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper, CourseMapper courseMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.courseMapper = courseMapper;
    }

    @Override
    public UserDto create(@NotNull UserDto dto) {
        logger.info("Creating user {}", dto);
        User user = userMapper.toEntity(dto);
        return userMapper.toDto(userRepository.save(user));
    }

    public List<UserDto> findAll() {
        logger.info("Fetching all users from repository");
        List<User> users = userRepository.findAll();
        logger.info("Found {} users in the database", users.size());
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
        user.setId(id);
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

    public UserDto findById(@NotNull Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with ID %d not found".formatted(id)));
        return userMapper.toDto(user);
    }

    public UserDto findByAlias(@NotNull String alias) {
        User user = userRepository.findByAlias(alias)
                .orElseThrow(() -> new ResourceNotFoundException("User with alias '%s' not found".formatted(alias)));
        return userMapper.toDto(user);
    }

    public UserDto findByEmail(@NotNull String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User with email '%s' not found".formatted(email)));
        return userMapper.toDto(user);
    }

    @Transactional
    public void changeRole(@NotNull Long id, @NotNull String role) {
        logger.info("Changing role of user with id {} to {}", id, role);
        userRepository.changeRole(id, Role.valueOf(role));
    }

    public boolean isEnrollable(@NotNull String role) {
        logger.info("Checking if user with role {} is enrollable", role);
        return userRepository.isEnrollable(Role.valueOf(role));
    }

    public boolean isExist(@NotNull Long id) {
        logger.info("Checking if user exists with {}", id);
        return userRepository.existsById(id);
    }

    public boolean isEnrolledToCourse(@NotNull Long id, @NotNull CourseDto courseDto, @NotNull String role) {
        logger.info("Checking if user {} is enrolled to course {}", id, courseDto.id());
        return userRepository.isEnrolled(id, courseMapper.toEntity(courseDto));
    }

    @Override
    public void enrollToCourse(@NotNull Long id, @NotNull CourseDto courseDto, @NotNull String role) {
        if (isEnrollable(role) || isEnrolledToCourse(id, courseDto, role) || !isExist(id)) {
            logger.info("User {} can't be enrolled to course {}", id, courseDto.id());
            throw new IllegalArgumentException("User %d is not enrollable or already enrolled to course %d".formatted(id, courseDto.id()));
        }
        userRepository.enrollToCourse(id, courseMapper.toEntity(courseDto));
    }

    @Override
    public void unenrollFromCourse(@NotNull Long id, @NotNull CourseDto courseDto, @NotNull String role) {
        logger.info("Unenrolling user {} from course {}", id, courseDto.id());
        userRepository.unenrollFromCourse(id, courseMapper.toEntity(courseDto));
    }
}
