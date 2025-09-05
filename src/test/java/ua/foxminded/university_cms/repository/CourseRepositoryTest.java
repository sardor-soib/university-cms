package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import ua.foxminded.university_cms.repository.entity.Course;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByNameContainingIgnoreCase_shouldReturnCourse() throws java.sql.SQLException {
        Course course1 = entityManager.find(Course.class, 1L); // Course A
        Course course2 = entityManager.find(Course.class, 2L); // Course B
        Course course3 = entityManager.find(Course.class, 3L); // Course C

        Optional<List<Course>> found = courseRepository.findByNameContainingIgnoreCase("course");
        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(3).contains(course1, course2, course3);

        found = courseRepository.findByNameContainingIgnoreCase("course a");
        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(1).contains(course1);
    }
}