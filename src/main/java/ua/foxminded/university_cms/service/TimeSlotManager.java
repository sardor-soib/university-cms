package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

public interface TimeSlotManager {

    boolean isExists(@NotNull Long id);

    TimeSlotDto findById(@NotNull Long id);

    List<TimeSlotDto> findByScheduleId(@NotNull Long scheduleId);

    List<TimeSlotDto> findAll();

    TimeSlotDto create(@NotNull TimeSlotDto timeSlotDto);

    TimeSlotDto update(@NotNull Long id, @NotNull TimeSlotDto timeSlotDto);

    void remove(@NotNull Long id);

}
