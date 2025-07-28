package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.service.mapper.StudentMapper;

public class StudentService {

    UserRepository studentRepository;
    StudentMapper studentMapper;

    @Autowired
    public StudentService(UserRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }


}
