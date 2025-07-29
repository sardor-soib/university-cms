package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.Optional;

public interface Schedulable {

    Optional<ScheduleDto> getSchedule(ScheduleDto scheduleDto);
}
