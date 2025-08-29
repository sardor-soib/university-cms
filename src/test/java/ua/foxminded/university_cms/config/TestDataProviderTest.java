package ua.foxminded.university_cms.config;

import org.junit.jupiter.api.Test;
import ua.foxminded.university_cms.repository.entity.*;

import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TestDataProviderTest {

    @Test
    void getTestGroups_shouldGenerateGroups() {
        List<Group> groups = TestDataProvider.getTestGroups();

        assertThat(groups).isNotEmpty();
        assertThat(groups).allSatisfy(group -> {
            assertThat(group.getName()).isNotBlank();
            assertThat(group.getId()).isNull(); // generated test data should not persist
        });
    }

    @Test
    void getTestCourses_shouldGenerateCourses() {
        List<Course> courses = TestDataProvider.getTestCourses();

        assertThat(courses).isNotEmpty();
        assertThat(courses).allSatisfy(course -> {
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
    void getTestSchedules_shouldGenerateSchedulesWithFiveTimeSlots() {
        List<User> users = TestDataProvider.getTestUsers().subList(0, 5); // small sample
        List<Schedule> schedules = TestDataProvider.getTestSchedules(users);

        assertThat(schedules).isNotEmpty();
        assertThat(schedules).isNotEmpty().allSatisfy(schedule -> {
            assertThat(schedule.getOwner()).isNotNull();
            assertThat(schedule.getLocalDate()).isNotNull();

            // should have exactly 5 timeslots
            assertThat(schedule.getTimeSlots()).hasSize(5);

            // check timeslots integrity
            schedule.getTimeSlots().forEach(slot -> {
                assertThat(slot.getStartTime()).isBefore(slot.getEndTime());
                assertThat(slot.getActivity()).isNotNull();
                assertThat(slot.getRoom()).startsWith("Room ");
                assertThat(slot.getSchedule()).isEqualTo(schedule); // back reference
            });
        });
    }

    @Test
    void getTestSchedules_timeslotsShouldCoverExpectedTimeRange() {
        List<User> users = TestDataProvider.getTestUsers().subList(0, 1);
        List<Schedule> schedules = TestDataProvider.getTestSchedules(users);

        Schedule schedule = schedules.get(0);
        List<TimeSlot> slots = schedule.getTimeSlots();

        // first slot starts at 08:00
        assertThat(slots.get(0).getStartTime()).isEqualTo(LocalTime.of(8, 0));
        // last slot ends at 18:00
        assertThat(slots.get(4).getEndTime()).isEqualTo(LocalTime.of(18, 0));
    }
}
