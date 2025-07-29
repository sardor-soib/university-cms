package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.foxminded.university_cms.repository.TimeSlotRepository;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.Optional;

public class TimeSlotManagerService implements TimeSlotManager {

    private static final Logger logger = LoggerFactory.getLogger(TimeSlotManagerService.class);


    private TimeSlotRepository timeSlotRepository;
    private TimeSlotMapper timeSlotMapper;

    TimeSlotManagerService(TimeSlotRepository timeSlotRepository, TimeSlotMapper timeSlotMapper) {
        this.timeSlotRepository = timeSlotRepository;
        this.timeSlotMapper = timeSlotMapper;
    }

    @Override
    public boolean isExist(TimeSlotDto timeSlotDto) {
        return timeSlotRepository.existsById(timeSlotDto.id());
    }

    @Override
    public Optional<TimeSlotDto> getTimeSlotByScheduleId(TimeSlotDto timeSlotDto) {
        logger.trace("Checking if time slot with ID {} exists", timeSlotDto.id());
        return timeSlotRepository.findByScheduleId(timeSlotDto.scheduleId()).map(timeSlotMapper::toDto);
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
