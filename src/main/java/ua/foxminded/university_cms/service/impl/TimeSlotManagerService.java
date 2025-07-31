package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.TimeSlotRepository;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;
import java.util.Optional;

@Service
public class TimeSlotManagerService implements TimeSlotManager {

    private static final Logger logger = LoggerFactory.getLogger(TimeSlotManagerService.class);


    private final TimeSlotRepository timeSlotRepository;
    private final TimeSlotMapper timeSlotMapper;

    TimeSlotManagerService(TimeSlotRepository timeSlotRepository, TimeSlotMapper timeSlotMapper) {
        this.timeSlotRepository = timeSlotRepository;
        this.timeSlotMapper = timeSlotMapper;
    }

    @Override
    public Optional<List<TimeSlotDto>> getTimeSlotsByScheduleId(TimeSlotDto timeSlotDto) {
        logger.trace("Getting time slots for schedule ID {}", timeSlotDto.scheduleId());
        return timeSlotRepository.findByScheduleId(timeSlotDto.scheduleId()).map(timeSlotMapper::toDtoList);
    }

    public TimeSlotDto save(TimeSlotDto timeSlotDto) {
        logger.trace("Saving time slot {}", timeSlotDto);
        TimeSlot timeSlot = timeSlotMapper.toEntity(timeSlotDto);
        return timeSlotMapper.toDto(timeSlotRepository.save(timeSlot));
    }

    public void remove(TimeSlotDto timeSlotDto) {
        logger.trace("Removing time slot with ID {}", timeSlotDto.id());
        timeSlotRepository.deleteById(timeSlotDto.id());
    }
}
