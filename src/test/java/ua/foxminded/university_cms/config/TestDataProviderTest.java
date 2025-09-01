package ua.foxminded.university_cms.config;

import org.junit.jupiter.api.Test;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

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
        List<User> users = TestDataProvider.getTestUsers();

        assertThat(users).hasSize(199); // because LongStream.range(1, 200)
        assertThat(users).allSatisfy(user -> {
            assertThat(user.getFullName()).isNotBlank();
            assertThat(user.getEmail()).contains("@example.com");
            assertThat(user.getAlias()).isNotBlank();
            assertThat(user.getRole()).isNotNull();
        });
    }

    @Test
    void getTestSchedules_shouldGenerateSchedulesWithTimeSlots() {
        List<User> users = List.of(
                new User(1L, "John Doe", "johndoe", "john@test.com", "pass", Role.STUDENT, "CS", 0, null, null, null),
                new User(2L, "Jane Smith", "janesmith", "jane@test.com", "pass", Role.TEACHER, "Math", 0, null, null, null)
        );

        List<Schedule> schedules = TestDataProvider.getTestSchedules(users);

        assertThat(schedules).isNotEmpty();
        assertThat(schedules).hasSizeLessThanOrEqualTo(20);

        // Each schedule should have exactly 5 timeslots
        schedules.forEach(schedule -> {
            assertThat(schedule.getTimeSlots()).hasSize(5);
            assertThat(schedule.getOwner()).isNotNull();
            assertThat(schedule.getLocalDate()).isEqualTo(LocalDate.now());
        });
    }

    @Test
    void getTestTimeSlots_shouldGenerate20TimeSlots() {
        List<TimeSlot> timeSlots = TestDataProvider.getTestTimeSlots();

        assertThat(timeSlots).hasSize(20);

        timeSlots.forEach(timeSlot -> {
            assertThat(timeSlot.getStartTime()).isNotNull();
            assertThat(timeSlot.getEndTime()).isNotNull();
            assertThat(timeSlot.getActivity()).isNotNull();
            assertThat(timeSlot.getRoom()).startsWith("Room ");
            assertThat(timeSlot.getSchedules()).isEmpty(); // Initially empty
        });
    }
}
