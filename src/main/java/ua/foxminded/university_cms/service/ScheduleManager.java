package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public interface ScheduleManager {

    boolean isExists(Long id);

    ScheduleDto create(ScheduleDto scheduleDto);

    ScheduleDto findDailySchedule(Long ownerId, Integer dayOfMonth);

    List<ScheduleDto> findMonthlySchedule(Long ownerId, Integer month);

    List<ScheduleDto> findAll();

    ScheduleDto update(Long id, ScheduleDto scheduleDto);

    void remove(Long id);
}