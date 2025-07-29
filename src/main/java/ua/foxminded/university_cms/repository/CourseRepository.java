package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.foxminded.university_cms.repository.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<List<Course>> findByName(String name);
}
