package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import ua.foxminded.university_cms.repository.entity.Course;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = CourseRepository.class))
@ActiveProfiles("test")
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByNameContainingIgnoreCase_shouldReturnCourse() throws SQLException {
        Optional<List<Course>> found = courseRepository.findByNameContainingIgnoreCase("course");
        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(3);

        found = courseRepository.findByNameContainingIgnoreCase("Course A");
        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(1);
        assertThat(found.get().get(0).getName()).isEqualTo("Course A");
    }
}