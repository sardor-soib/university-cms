package ua.foxminded.university_cms.repository;

import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Student;

@Repository
public interface StudentRepository extends UserRepository<Student> {
}