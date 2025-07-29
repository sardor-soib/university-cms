package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.Optional;

public interface TimeSlotManager {

    boolean isExist(TimeSlotDto timeSlotDto);

    Optional<TimeSlotDto> getTimeSlotByScheduleId(TimeSlotDto timeSlotDto);

    TimeSlotDto save(TimeSlotDto timeSlotDto);

    void remove(TimeSlotDto timeSlotDto);

}
