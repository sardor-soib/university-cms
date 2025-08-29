package ua.foxminded.university_cms.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class ScheduleRepositoryTest {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByOwnerId_shouldReturnSchedules() {
        User user1 = entityManager.find(User.class, 1L); // User One
        Schedule schedule1 = entityManager.find(Schedule.class, 1L); // Schedule 1

        Optional<List<Schedule>> found = scheduleRepository.findByOwnerId(user1.getId());

        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(2); // User One has 2 schedules
        assertThat(found.get()).contains(schedule1, entityManager.find(Schedule.class, 3L));
    }

    @Test
    void findByLocalDate_shouldReturnSchedules() {
        Schedule schedule1 = entityManager.find(Schedule.class, 1L); // Schedule 1

        Optional<List<Schedule>> found = scheduleRepository.findByLocalDate(schedule1.getLocalDate());

        assertThat(found).isPresent();
        assertThat(found.get()).hasSize(2); // Two schedules on CURRENT_DATE
        assertThat(found.get()).contains(schedule1, entityManager.find(Schedule.class, 2L));
    }

    @Test
    void findByOwnerAndDate_shouldReturnSchedule() throws java.sql.SQLException {
        User user1 = entityManager.find(User.class, 1L); // User One
        Schedule schedule1 = entityManager.find(Schedule.class, 1L); // Schedule 1

        Optional<Schedule> found = scheduleRepository.findByOwnerAndDate(user1.getId(), schedule1.getLocalDate());

        assertThat(found).isPresent().contains(schedule1);
    }

    @Test
    void findByOwnerAndMonth_shouldReturnSchedules() throws java.sql.SQLException {
        User user1 = entityManager.find(User.class, 1L); // User One
        Schedule schedule1 = entityManager.find(Schedule.class, 1L); // Schedule 1
        Schedule schedule3 = entityManager.find(Schedule.class, 3L); // Schedule 3

        LocalDate startDate = LocalDate.now().withDayOfMonth(1);
        LocalDate endDate = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

        List<Schedule> found = scheduleRepository.findByOwnerAndMonth(user1.getId(), startDate, endDate);

        assertThat(found).hasSize(2).contains(schedule1, schedule3);
    }
}