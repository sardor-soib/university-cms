package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public interface ScheduleManager {

    boolean isExists(@NotNull Long id);

    ScheduleDto create(@NotNull ScheduleDto scheduleDto);

    ScheduleDto findDailySchedule(@NotNull Long ownerId, Integer dayOfMonth);

    List<ScheduleDto> findMonthlySchedule(@NotNull Long ownerId, Integer month);

    List<ScheduleDto> findAll();

    ScheduleDto update(@NotNull Long id, @NotNull ScheduleDto scheduleDto);

    void remove(@NotNull Long id);
}