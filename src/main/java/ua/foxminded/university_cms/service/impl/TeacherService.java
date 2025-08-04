package ua.foxminded.university_cms.service.impl;

import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.TeacherDto;

@Service
public class TeacherService extends AbstractUserService<Teacher, TeacherDto> {

    UserRepository<Teacher> userRepository;
    UserMapper<Teacher, TeacherDto> userMapper;

    public TeacherService(UserRepository<Teacher> userRepository, UserMapper<Teacher, TeacherDto> userMapper) {
        super(userRepository, userMapper, TeacherDto::new);
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }
}