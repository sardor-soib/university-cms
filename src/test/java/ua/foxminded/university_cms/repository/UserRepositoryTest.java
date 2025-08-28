package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByKeyFieldsContainingIgnoreCase_shouldReturnMatchingUsers() throws java.sql.SQLException {
        User user1 = entityManager.find(User.class, 1L); // User One
        User user2 = entityManager.find(User.class, 2L); // User Two
        User user3 = entityManager.find(User.class, 3L); // User Three

        List<User> foundByFullName = userRepository.findByKeyFieldsContainingIgnoreCase("user");
        assertThat(foundByFullName).hasSize(3).contains(user1, user2, user3);

        List<User> foundByAlias = userRepository.findByKeyFieldsContainingIgnoreCase("userone");
        assertThat(foundByAlias).hasSize(1).contains(user1);
    }

    @Test
    void changeRole_shouldUpdateRole() throws java.sql.SQLException {
        User user1 = entityManager.find(User.class, 1L); // User One
        userRepository.changeRole(user1.getId(), Role.TEACHER);


        User updatedUser = entityManager.find(User.class, 1L);
        assertThat(updatedUser.getRole()).isEqualTo(Role.TEACHER);
    }

    @Test
    void isEnrollable_shouldReturnTrueForStudent() {
        User user1 = entityManager.find(User.class, 1L); // User One (STUDENT)
        assertThat(userRepository.isEnrollable(user1)).isTrue();
    }

    @Test
    void isEnrolled_shouldReturnTrueWhenUserIsEnrolled() {
        User user1 = entityManager.find(User.class, 1L); // User One
        Course course1 = entityManager.find(Course.class, 1L); // Course A

        // User One is already enrolled in Course A in R__Insert_test_data.sql
        assertThat(userRepository.isEnrolled(user1.getId(), course1)).isTrue();
    }

    @Test
    void enrollToCourse_shouldAddCourseToUser() {
        User user3 = entityManager.find(User.class, 3L); // User Three (STUDENT, not enrolled in any course)
        Course course1 = entityManager.find(Course.class, 1L); // Course A

        userRepository.enrollToCourse(user3.getId(), course1);


        User updatedUser = entityManager.find(User.class, 3L);
        assertThat(updatedUser.getCourses()).contains(course1);
    }

    @Test
    void assignToGroup_shouldSetGroupToUser() {
        User user3 = entityManager.find(User.class, 3L); // User Three (ADMIN, no group)
        Group group3 = entityManager.find(Group.class, 3L); // GroupZ

        userRepository.assignToGroup(user3.getId(), group3);


        User updatedUser = entityManager.find(User.class, 3L);
        assertThat(updatedUser.getGroup()).isEqualTo(group3);
    }
}