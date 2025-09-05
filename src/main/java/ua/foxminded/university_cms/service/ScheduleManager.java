package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.YearMonth;
import java.util.List;

public interface ScheduleManager extends Schedulable {

    boolean isExists(@NotNull Long id);

    ScheduleDto create(@NotNull ScheduleDto scheduleDto, @NotNull List<TimeSlotDto> timeSlots);

    ScheduleDto findById(@NotNull Long id);

    List<ScheduleDto> findByOwnerId(@NotNull Long ownerId);

    List<ScheduleDto> findByDay(@NotNull String localDate);

    List<ScheduleDto> findByMonth(@NotNull YearMonth yearMonth);

    List<ScheduleDto> findAll();

    ScheduleDto update(@NotNull Long id, @NotNull ScheduleDto scheduleDto);

    void remove(@NotNull Long id);
}