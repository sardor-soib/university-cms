package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.StudentManager;
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.Optional;

@Service
public class StudentService extends AbstractUserService<Student, StudentDto> implements StudentManager {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    UserRepository<Student> userRepository;
    UserMapper<Student, StudentDto> userMapper;
    CourseMapper courseMapper;

    @Autowired
    public StudentService(UserRepository<Student> userRepository, UserMapper<Student, StudentDto> userMapper, CourseMapper courseMapper) {
        super(userRepository, userMapper);
        this.userRepository = userRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public boolean isEnrolledToCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        Optional<Student> student = userRepository.findById(studentDto.getId());
        if (student.isEmpty()) {
            throw new ServiceException("Student not found with ID: " + studentDto.getId());
        }

        return student.get().getCourses().contains(courseMapper.toEntity(courseDto));
    }

    @Override
    public void enrollToCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        // Check if already assigned
        if (isEnrolledToCourse(studentDto, courseDto)) {
            logger.debug("Student {} is already assigned to course {}", studentDto.getId(), courseDto.id());
            return;
        }

        // Get managed entities
        Optional<Student> student = userRepository.findById(studentDto.getId());
        if (student.isEmpty()) {
            throw new ServiceException("Student not found with ID: " + studentDto.getId());
        }

        // Add course to student's courses
        student.get().getCourses().add(courseMapper.toEntity(courseDto));
        userRepository.save(student.get());

        logger.debug("Student {} enrolled to course {}", studentDto.getId(), courseDto.id());
    }

    @Override
    public void unenrollFromCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        // Check if actually assigned
        if (!isEnrolledToCourse(studentDto, courseDto)) {
            logger.debug("Student {} is not assigned to course {}", studentDto.getId(), courseDto.id());
            return;
        }

        // Get managed entities
        Optional<Student> student = userRepository.findById(studentDto.getId());
        if (student.isEmpty()) {
            throw new ServiceException("Student not found with ID: " + studentDto.getId());
        }

        // Remove course from student's courses
        student.get().getCourses().remove(courseMapper.toEntity(courseDto));
        userRepository.save(student.get());

        logger.debug("Student {} unenrolled from course {}", studentDto.getId(), courseDto.id());
    }
}