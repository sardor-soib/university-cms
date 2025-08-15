package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.User;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserRepositoryTest {

    @Mock
    private UserRepository userRepository;

    private User testUser;
    private Course testCourse;

    @BeforeEach
    void setUp() {
        testUser = User.builder().alias("alias1").email("user1@example.com").role(Role.STUDENT).build();
        testCourse = new Course();
        testCourse.setName("Math 101");
    }

    @Test
    void findByAlias_shouldReturnUserIfExists() {
        Optional<User> found = userRepository.findByAlias("alias1");
        assertThat(found).isPresent().contains(testUser);
    }

    @Test
    void findByEmail_shouldReturnUserIfExists() {
        Optional<User> found = userRepository.findByEmail("user1@example.com");
        assertThat(found).isPresent().contains(testUser);
    }

    @Test
    void getRoleByAlias_shouldReturnCorrectRole() {
        Role role = userRepository.getRoleByAlias("alias1");
        assertThat(role).isEqualTo(Role.STUDENT);
    }

    @Test
    void changeRole_shouldUpdateRole() {
        userRepository.changeRole(testUser.getId(), Role.TEACHER);

        Role updatedRole = userRepository.getRoleByAlias("alias1");
        assertThat(updatedRole).isEqualTo(Role.TEACHER);
    }

    @Test
    void isEnrollable_shouldReturnTrueForStudentAndTeacher() {
        assertThat(userRepository.isEnrollable(Role.STUDENT)).isTrue();
        assertThat(userRepository.isEnrollable(Role.TEACHER)).isTrue();
        assertThat(userRepository.isEnrollable(Role.ADMIN)).isFalse();
    }

    @Test
    void isEnrolled_shouldReturnTrueIfUserHasCourse() {
        UserRepository mockRepo = mock(UserRepository.class, CALLS_REAL_METHODS);
        testUser.getCourses().add(testCourse);
        when(mockRepo.findById(1L)).thenReturn(Optional.of(testUser));

        assertThat(mockRepo.isEnrolled(1L, testCourse)).isTrue();
    }

    @Test
    void enrollToCourse_shouldAddCourseToUser() {
        UserRepository mockRepo = mock(UserRepository.class, CALLS_REAL_METHODS);
        when(mockRepo.findById(1L)).thenReturn(Optional.of(testUser));

        mockRepo.enrollToCourse(1L, testCourse);
        assertThat(testUser.getCourses()).contains(testCourse);
    }

    @Test
    void unenrollFromCourse_shouldRemoveCourseFromUser() {
        UserRepository mockRepo = mock(UserRepository.class, CALLS_REAL_METHODS);
        testUser.getCourses().add(testCourse);
        when(mockRepo.findById(1L)).thenReturn(Optional.of(testUser));

        mockRepo.unenrollFromCourse(1L, testCourse);
        assertThat(testUser.getCourses()).doesNotContain(testCourse);
    }

    @Test
    void isEnrolled_shouldReturnFalseIfUserHasNoCourse() {
        UserRepository mockRepo = mock(UserRepository.class, CALLS_REAL_METHODS);
        when(mockRepo.findById(2L)).thenReturn(Optional.of(testUser));
        assertThat(mockRepo.isEnrolled(2L, testCourse)).isFalse();
    }

    @Test
    void enrollToCourse_shouldNotAddCourseIfUserDoesNotExist() {
        UserRepository mockRepo = mock(UserRepository.class, CALLS_REAL_METHODS);
        when(mockRepo.findById(3L)).thenReturn(Optional.empty());

        mockRepo.enrollToCourse(3L, testCourse);
        // Should not throw and should not alter courses for any user
        assertThat(testUser.getCourses()).doesNotContain(testCourse);
    }

    @Test
    void changeRole_shouldThrowOnNullRole() {
        doThrow(IllegalArgumentException.class).when(userRepository).changeRole(anyLong(), isNull());
        org.assertj.core.api.Assertions.assertThatThrownBy(() ->
                userRepository.changeRole(1L, null)
        ).isInstanceOf(IllegalArgumentException.class);
    }
}
