package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

public interface TimeSlotManager {

    TimeSlotDto findById(Long id);

    List<TimeSlotDto> findByScheduleId(Long scheduleId);

    List<TimeSlotDto> findAll();

    TimeSlotDto create(TimeSlotDto timeSlotDto);

    TimeSlotDto update(Long id, TimeSlotDto timeSlotDto);

    void remove(Long id);

}
