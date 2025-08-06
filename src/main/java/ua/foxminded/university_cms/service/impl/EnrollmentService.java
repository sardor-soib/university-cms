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
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Optional;

@Service
public class EnrollmentService {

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

    public boolean isEnrolledToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) throws ServiceException {
        User user = getUserOrThrow(userDto.getId());
        if (user instanceof HasCourse hasCourseUser) {
            return hasCourseUser.getCourses().contains(courseMapper.toEntity(courseDto));
        }
        return false;
    }

    public void enrollToCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) throws ServiceException {
        if (isEnrolledToCourse(userDto, courseDto)) {
            logger.debug("User {} is already assigned to course {}", userDto.getId(), courseDto.id());
            return;
        }

        User user = getUserOrThrow(userDto.getId());
        if (user instanceof HasCourse hasCourseUser) {
            hasCourseUser.getCourses().add(courseMapper.toEntity(courseDto));
            saveUser(user);
            logger.debug("User {} enrolled to course {}", userDto.getId(), courseDto.id());
        }
    }

    public void unenrollFromCourse(@NotNull UserDto userDto, @NotNull CourseDto courseDto) throws ServiceException {
        if (!isEnrolledToCourse(userDto, courseDto)) {
            logger.debug("User {} is not assigned to course {}", userDto.getId(), courseDto.id());
            return;
        }

        User user = getUserOrThrow(userDto.getId());
        if (user instanceof HasCourse hasCourseUser) {
            hasCourseUser.getCourses().remove(courseMapper.toEntity(courseDto));
            saveUser(user);
            logger.debug("User {} unenrolled from course {}", userDto.getId(), courseDto.id());
        }
    }

    private User getUserOrThrow(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            return student.get();
        }

        Optional<Teacher> teacher = teacherRepository.findById(id);
        if (teacher.isPresent()) {
            return teacher.get();
        }

        throw new ServiceException(String.format("User not found with ID: %d", id));
    }

    private void saveUser(User user) {
        if (user instanceof Student student) {
            studentRepository.save(student);
        } else if (user instanceof Teacher teacher) {
            teacherRepository.save(teacher);
        } else {
            throw new ServiceException("Unsupported user type: " + user.getClass());
        }
    }
}