package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.foxminded.university_cms.repository.entity.Course;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<List<Course>> findByName(String name) throws SQLException;

    Optional<List<Course>> findByTeacherId(Long teacherId) throws SQLException;

    Optional<List<Course>> findByGroupId(Long groupId) throws SQLException;

    Optional<List<Course>> findBySemesterId(Long semesterId) throws SQLException;

    boolean existsByName(String name) throws SQLException;
}
