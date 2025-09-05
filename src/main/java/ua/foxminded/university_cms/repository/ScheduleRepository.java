package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Schedule;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByOwnerId(Long ownerId);

    List<Schedule> findByLocalDate(LocalDate localDate);

    Optional<Schedule> findByOwnerIdAndLocalDate(Long ownerId, LocalDate localDate);

    List<Schedule> findByLocalDateBetween(LocalDate startDate, LocalDate endDate);

    List<Schedule> findByOwnerIdAndLocalDateBetween(Long ownerId, LocalDate startDate, LocalDate endDate);
}
