package ua.foxminded.university_cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.Schedule;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    Optional<List<Schedule>> findByOwnerId(Long ownerId);

    Optional<List<Schedule>> findByLocalDate(LocalDate localDate);

    @Query("SELECT s FROM Schedule s " +
            "WHERE s.owner.id = :userId " +
            "AND s.localDate = :date")
    Optional<Schedule> findByOwnerAndDate(@Param("userId") Long userId, @Param("date") LocalDate date) throws java.sql.SQLException;

    @Query("SELECT s FROM Schedule s " +
            "WHERE s.owner.id = :userId " +
            "AND s.localDate BETWEEN :startDate AND :endDate")
    List<Schedule> findByOwnerAndMonth(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    ) throws java.sql.SQLException;


}
