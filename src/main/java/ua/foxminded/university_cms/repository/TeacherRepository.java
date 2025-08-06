package ua.foxminded.university_cms.repository;

import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Teacher;

@Repository
public interface TeacherRepository extends UserRepository<Teacher> {
}