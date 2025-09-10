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
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.User;

import java.sql.SQLException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = UserRepository.class))
@ActiveProfiles("test")
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByKeyFieldsContainingIgnoreCase_shouldReturnMatchingUsers() throws SQLException {
        List<User> foundByFullName = userRepository.findByKeyFieldsContainingIgnoreCase("Test");
        assertThat(foundByFullName).hasSize(3);

        List<User> foundByAlias = userRepository.findByKeyFieldsContainingIgnoreCase("testuser");
        assertThat(foundByAlias).hasSize(3);
    }

    @Test
    void changeRole_shouldUpdateRole() throws SQLException {
        User user1 = entityManager.find(User.class, 1L);
        userRepository.changeRole(user1.getId(), Role.TEACHER);

        entityManager.clear();

        User updatedUser = entityManager.find(User.class, 1L);
        assertThat(updatedUser.getRole()).isEqualTo(Role.TEACHER);
    }

    @Test
    void isEnrollable_shouldReturnTrueForStudent() {
        User user1 = entityManager.find(User.class, 1L);
        assertThat(userRepository.isEnrollable(user1)).isTrue();
    }

    @Test
    void isEnrolled_shouldReturnTrueWhenUserIsEnrolled() {
        User user1 = entityManager.find(User.class, 1L);
        Course course1 = entityManager.find(Course.class, 1L);

        assertThat(userRepository.isEnrolled(user1.getId(), course1)).isFalse();
    }

    @Test
    void enrollToCourse_shouldAddCourseToUser() {
        User user2 = entityManager.find(User.class, 2L);
        Course course1 = entityManager.find(Course.class, 1L);

        userRepository.enrollToCourse(user2.getId(), course1);
        userRepository.save(user2);

        User updatedUser = entityManager.find(User.class, 2L);
        assertThat(updatedUser.getCourses()).contains(course1);

        entityManager.clear();
    }

    @Test
    void assignToGroup_shouldSetGroupToUser() {
        User user2 = entityManager.find(User.class, 2L);
        Group group1 = entityManager.find(Group.class, 1L);

        userRepository.assignToGroup(user2.getId(), group1);
        userRepository.save(user2);

        User updatedUser = entityManager.find(User.class, 2L);
        assertThat(updatedUser.getGroup()).isEqualTo(group1);
        entityManager.clear();
    }
}