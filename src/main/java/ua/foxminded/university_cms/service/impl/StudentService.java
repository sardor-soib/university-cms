package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.UserRepository;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.mapper.CourseMapper;
import ua.foxminded.university_cms.service.mapper.StudentMapper;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.Set;

@Service
public class StudentService extends AbstractUserService<Student, StudentDto> {

    @Autowired
    public StudentService(UserRepository<Student> userRepository, StudentMapper studentMapper, CourseMapper courseMapper) {
        super(userRepository, studentMapper, "Student");
    }

    // Retrieves the set of course IDs that the specified student is enrolled in
    public Set<Long> getCoursId(Long studentId) {
        return findById(studentId).courses();
    }

    // Retrieves the group ID that the specified student belongs to
    public Long getGroupId(Long studentId) {
        return findById(studentId).groupId();
    }
}