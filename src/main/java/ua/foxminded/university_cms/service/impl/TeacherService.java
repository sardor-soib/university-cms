package ua.foxminded.university_cms.service.impl;

import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.mapper.UserMapper;
import ua.foxminded.university_cms.web.dto.TeacherDto;

public class TeacherService extends AbstractUserService<Teacher, TeacherDto> {

    public TeacherService(UserRepository<Teacher> userRepository, UserMapper<Teacher, TeacherDto> userMapper) {
        super(userRepository, userMapper);
    }
}