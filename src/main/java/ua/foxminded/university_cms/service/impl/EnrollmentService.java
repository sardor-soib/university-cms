package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.service.EnrollmentManager;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.GroupMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.GroupDto;
import ua.foxminded.university_cms.web.dto.UserDto;


@Service
public class EnrollmentService implements EnrollmentManager {

    private static final Logger logger = LoggerFactory.getLogger(EnrollmentService.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final CourseMapper courseMapper;
    private final GroupMapper groupMapper;

    public EnrollmentService(UserRepository userRepository, UserMapper userMapper, CourseMapper courseMapper, GroupMapper groupMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.courseMapper = courseMapper;
        this.groupMapper = groupMapper;
    }

    @Override
    public boolean isEnrollable(@NotNull UserDto userDto) {
        logger.info("Checking if user with role {} is enrollable", userDto.role());
        return userRepository.isEnrollable(userMapper.toEntity(userDto));
    }

    @Override
    public boolean isEnrolledToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) {
        logger.info("Checking if user {} is enrolled to course {}", userDto.id(), courseDto.id());
        return userRepository.isEnrolled(userDto.id(), courseMapper.toEntity(courseDto));
    }

    @Override
    public void enrollToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) {
        if (isEnrollable(userDto) || isEnrolledToCourse(userDto, courseDto) || !userRepository.existsById(userDto.id())) {
            logger.info("User {} can't be enrolled to course {}", userDto.id(), courseDto.id());
            throw new IllegalArgumentException("User %d is not enrollable or already enrolled to course %d".formatted(userDto.id(), courseDto.id()));
        }
        userRepository.enrollToCourse(userDto.id(), courseMapper.toEntity(courseDto));
    }

    @Override
    public void unenrollFromCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) {
        logger.info("Unenrolling user {} from course {}", userDto.id(), courseDto.id());
        userRepository.unenrollFromCourse(userDto.id(), courseMapper.toEntity(courseDto));
    }

    @Override
    public boolean isAssignedToGroup(@NotNull Long id, GroupDto groupDto) {
        logger.info("Checking if user {} is assigned to group {}", id, groupDto.id());
        return userRepository.isAssignedToGroup(id);
    }

    public void assignToGroup(@NotNull Long id, GroupDto groupDto) {
        logger.info("Assigning user {} to group {}", id, groupDto.id());
        userRepository.assignToGroup(id, groupMapper.toEntity(groupDto));
    }

    @Override
    public void unassignFromGroup(Long id, GroupDto groupDto) {
        logger.info("Unassigning user {} from group {}", id, groupDto.id());
        userRepository.unassignFromGroup(id, groupMapper.toEntity(groupDto));
    }
}
