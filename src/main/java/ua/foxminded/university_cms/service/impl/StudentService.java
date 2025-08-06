package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.mapper.StudentMapper;
import ua.foxminded.university_cms.web.dto.StudentDto;

@Service
public class StudentService extends UserService<Student, StudentDto> {

    @Autowired
    public StudentService(UserRepository<Student> userRepository, StudentMapper studentMapper) {
        super(userRepository, studentMapper, StudentDto::new);
    }
}