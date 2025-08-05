package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public interface Schedulable {

    ScheduleDto findDailySchedule(Long ownerId, Integer dayOfMonth);

    List<ScheduleDto> findMonthlySchedule(Long ownerId, Integer month);
}
