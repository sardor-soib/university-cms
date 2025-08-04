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
    CourseMapper courseMapper;

    @Autowired
    public StudentService(UserRepository<Student> userRepository, UserMapper<Student, StudentDto> userMapper, CourseMapper courseMapper) {
        super(userRepository, userMapper, StudentDto::new);
        this.userRepository = userRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public boolean isEnrolledToCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        Student student = getStudentOrThrow(studentDto.getId());
        return student.getCourses().contains(courseMapper.toEntity(courseDto));
    }

    @Override
    public void enrollToCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        // Check if already assigned
        if (isEnrolledToCourse(studentDto, courseDto)) {
            logger.debug("Student {} is already assigned to course {}", studentDto.getId(), courseDto.id());
            return;
        }

        Student student = getStudentOrThrow(studentDto.getId());

        student.getCourses().add(courseMapper.toEntity(courseDto));
        userRepository.save(student);

        logger.debug("Student {} enrolled to course {}", studentDto.getId(), courseDto.id());
    }

    @Override
    public void unenrollFromCourse(@NotNull StudentDto studentDto, @NotNull CourseDto courseDto) throws ServiceException {

        // Check if actually assigned
        if (!isEnrolledToCourse(studentDto, courseDto)) {
            logger.debug("Student {} is not assigned to course {}", studentDto.getId(), courseDto.id());
            return;
        }

        Student student = getStudentOrThrow(studentDto.getId());

        student.getCourses().remove(courseMapper.toEntity(courseDto));
        userRepository.save(student);

        logger.debug("Student {} unenrolled from course {}", studentDto.getId(), courseDto.id());
    }

    private Student getStudentOrThrow(Long id) {
        Optional<Student> student = userRepository.findById(id);
        if (student.isEmpty()) {
            throw new ServiceException(String.format("Student not found with ID: %d", id));
        }
        return student.get();
    }
}