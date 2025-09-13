package ua.foxminded.university_cms.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TestDataProviderTest {

    @Test
    void getTestGroups_shouldGenerateGroups() {
        List<Group> groups = TestDataProvider.getTestGroups();

        assertThat(groups).isNotEmpty().allSatisfy(group -> {
            assertThat(group.getName()).isNotBlank();
            assertThat(group.getId()).isNull(); // generated test data should not persist
        });
    }

    @Test
    void getTestCourses_shouldGenerateCourses() {
        List<Course> courses = TestDataProvider.getTestCourses();

        assertThat(courses).isNotEmpty().allSatisfy(course -> {
            assertThat(course.getName()).isNotBlank();
            assertThat(course.getDescription()).contains("Description");
        });
    }

    @Test
    void getTestUsers_shouldGenerateUsers() {
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        when(passwordEncoder.encode(anyString())).thenReturn("hashedPassword");

        List<User> users = TestDataProvider.getTestUsers(passwordEncoder);

        // because LongStream.range(1, 200)
        assertThat(users).hasSize(199).allSatisfy(user -> {
            assertThat(user.getFullName()).isNotBlank();
            assertThat(user.getEmail()).contains("@example.com");
            assertThat(user.getAlias()).isNotBlank();
            assertThat(user.getRole()).isNotNull();
            assertThat(user.getPassword()).isEqualTo("hashedPassword");
        });
    }

    @Test
    void getTestSchedules_shouldGenerateSchedules() {
        List<User> users = List.of(
                new User(1L, "John Doe", "johndoe", "john@test.com", "pass", Role.STUDENT, "CS", 0, null, null, null),
                new User(2L, "Jane Smith", "janesmith", "jane@test.com", "pass", Role.TEACHER, "Math", 0, null, null, null)
        );

        List<Schedule> schedules = TestDataProvider.getTestSchedules(users);

        assertThat(schedules).isNotEmpty().hasSizeLessThanOrEqualTo(20);
    }

    @Test
    void getTestTimeSlots_shouldGenerateCorrectTimeSlots() {
        List<User> users = List.of(
                new User(1L, "John Doe", "johndoe", "john@test.com", "pass", Role.STUDENT, "CS", 0, null, null, null)
        );
        List<Schedule> schedules = List.of(
                new Schedule(1L, users.get(0), LocalDate.now(), null),
                new Schedule(2L, users.get(0), LocalDate.now(), null)
        );

        List<TimeSlot> timeSlots = TestDataProvider.getTestTimeSlots(schedules);

        assertThat(timeSlots).hasSize(10); // 5 timeslots per 2 schedules
    }

}
