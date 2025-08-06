package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.mapper.TeacherMapper;
import ua.foxminded.university_cms.web.dto.TeacherDto;

@Service
public class TeacherService extends UserService<Teacher, TeacherDto> {

    @Autowired
    public TeacherService(UserRepository<Teacher> userRepository, TeacherMapper teacherMapper) {
        super(userRepository, teacherMapper, TeacherDto::new);
    }
}