package ua.foxminded.university_cms.repository;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ua.foxminded.university_cms.repository.entity.TimeSlot;

import java.util.List;

@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByScheduleIdOrderByStartTimeAsc(Long scheduleId);

    @Modifying
    @Query("DELETE FROM TimeSlot ts WHERE ts.id = :id")
    void deleteById(@NotNull Long id);
}
