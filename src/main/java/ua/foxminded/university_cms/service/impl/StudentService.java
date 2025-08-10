package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.CourseDto;
import ua.foxminded.university_cms.web.dto.GroupDto;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService extends AbstractUserService<Student, StudentDto> {

    @Autowired
    public StudentService(UserRepository<Student> userRepository, UserMapper userMapper,
                          CourseMapper courseMapper) {
        super(userRepository, 
              userMapper::toDto, 
              userMapper::toEntity, 
              userMapper::toStudentDtoList, 
              "Student");
    }

    public Set<Long> getCoursId(Long studentId) {
        return findById(studentId).courses();
    }

    public Long getGroupId(Long studentId) {
        return findById(studentId).groupId();
    }
}