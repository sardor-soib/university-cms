package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;
import java.util.Optional;

public interface TimeSlotManager {

    Optional<List<TimeSlotDto>> getTimeSlotsByScheduleId(TimeSlotDto timeSlotDto);

    TimeSlotDto save(TimeSlotDto timeSlotDto);

    void remove(TimeSlotDto timeSlotDto);

}
