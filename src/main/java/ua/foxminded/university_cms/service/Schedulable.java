package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;
import java.util.Optional;

public interface Schedulable {

    ScheduleDto findDailySchedule(Long ownerId);

    List<ScheduleDto> findMonthlySchedule(Long ownerId);
}
