package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Schedule;

import java.time.Month;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    Optional<Schedule> findByOwnerIdAndDayOfMonth(Long ownerId, Integer dayOfMonth);

    Optional<List<Schedule>> findByOwnerIdAndMonth(Long ownerId, Month month);
}
