package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.HasCourse;
import ua.foxminded.university_cms.repository.StudentRepository;
import ua.foxminded.university_cms.repository.TeacherRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.EnrollmentManager;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;


@Service
public class EnrollmentService implements EnrollmentManager {

    private static final Logger logger = LoggerFactory.getLogger(EnrollmentService.class);

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    @Autowired
    public EnrollmentService(StudentRepository studentRepository, TeacherRepository teacherRepository, CourseMapper courseMapper) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public boolean isEnrolledToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType) {
        User user = findUserByTypeAndId(userId, userType);
        if (user instanceof HasCourse hasCourseUser) {
            return hasCourseUser.getCourses().stream()
                    .anyMatch(course -> course.getId().equals(courseDto.id()));
        }
        return false;
    }

    @Override
    public void enrollToCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType) {
        if (isEnrolledToCourse(userId, courseDto, userType)) {
            logger.info("User {} is already enrolled to course {}", userId, courseDto.id());
            return;
        }

        User user = findUserByTypeAndId(userId, userType);
        if (user instanceof HasCourse hasCourseUser) {
            hasCourseUser.getCourses().add(courseMapper.toEntity(courseDto));
            saveUser(user, userType);
            logger.info("User {} enrolled to course {}", userId, courseDto.id());
        }
    }

    @Override
    public void unenrollFromCourse(@NotNull Long userId, @NotNull CourseDto courseDto, @NotNull String userType) {
        if (!isEnrolledToCourse(userId, courseDto, userType)) {
            logger.info("User {} is not enrolled to course {}", userId, courseDto.id());
            return;
        }

        User user = findUserByTypeAndId(userId, userType);
        if (user instanceof HasCourse hasCourseUser) {
            hasCourseUser.getCourses().removeIf(course -> course.getId().equals(courseDto.id()));
            saveUser(user, userType);
            logger.info("User {} unenrolled from course {}", userId, courseDto.id());
        }
    }

    // Retrieves a user entity based on their type (student or teacher) and ID
    // Uses pattern matching to delegate to appropriate repository
    private User findUserByTypeAndId(Long userId, String userType) {
        return switch (userType.toLowerCase()) {
            case "student" -> studentRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException(String.format("Student with ID %d not found", userId)));
            case "teacher" -> teacherRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException(String.format("Teacher with ID %d not found", userId)));
            default -> throw new IllegalArgumentException("Unknown user type: " + userType);
        };
    }

    // Persists user changes based on their type using appropriate repository
    // Requires type casting due to generic repository constraints
    private void saveUser(User user, String userType) {
        switch (userType.toLowerCase()) {
            case "student" -> studentRepository.save((Student) user);
            case "teacher" -> teacherRepository.save((Teacher) user);
            default -> throw new IllegalArgumentException("Unknown user type: " + userType);
        }
    }


}