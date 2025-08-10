package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherService extends AbstractUserService<Teacher, TeacherDto> {

    private final CourseMapper courseMapper;

    @Autowired
    public TeacherService(UserRepository<Teacher> userRepository, UserMapper userMapper,
                          CourseMapper courseMapper) {
        super(userRepository, 
              userMapper::toDto, 
              userMapper::toEntity, 
              userMapper::toTeacherDtoList, 
              "Teacher");
        this.courseMapper = courseMapper;
    }

    public List<CourseDto> getCourses(Long teacherId) {
        Optional<Teacher> teacher = userRepository.findById(teacherId);
        if (teacher.isPresent()) {
            return courseMapper.toDtoList(teacher.get().getCourses().stream().toList());
        }
        return Collections.emptyList();
    }
}