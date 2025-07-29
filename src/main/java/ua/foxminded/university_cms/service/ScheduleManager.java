package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.Optional;

public interface ScheduleManager {

    Optional<ScheduleDto> getSchedule(ScheduleDto scheduleDto);

    ScheduleDto saveSchedule(ScheduleDto scheduleDto);

    void removeSchedule(ScheduleDto scheduleDto);
}