package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.foxminded.university_cms.repository.TimeSlotRepository;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

@Service
public class TimeSlotService implements TimeSlotManager {

    private static final Logger logger = LoggerFactory.getLogger(TimeSlotService.class);


    private final TimeSlotRepository timeSlotRepository;
    private final TimeSlotMapper timeSlotMapper;

    TimeSlotService(TimeSlotRepository timeSlotRepository, TimeSlotMapper timeSlotMapper) {
        this.timeSlotRepository = timeSlotRepository;
        this.timeSlotMapper = timeSlotMapper;
    }

    @Override
    public boolean isExists(@NotNull Long id) {
        logger.info("Checking if time slot exists for ID {}", id);
        return timeSlotRepository.existsById(id);
    }

    @Override
    public TimeSlotDto findById(@NotNull Long id) {
        logger.info("Getting time slot by ID {}", id);
        return timeSlotRepository.findById(id)
                .map(timeSlotMapper::toDto).orElse(TimeSlotDto.builder().build());
    }

    @Override
    public List<TimeSlotDto> findByScheduleId(@NotNull Long scheduleId) {
        logger.info("Getting time slots for schedule ID {}", scheduleId);
        timeSlotRepository.flush();
        List<TimeSlot> timeSlots = timeSlotRepository.findByScheduleIdOrderByStartTimeAsc(scheduleId);
        logger.info("Found {} timeslots for schedule {}", timeSlots.size(), scheduleId);
        return timeSlotMapper.toDtoList(timeSlots);
    }

    @Override
    public List<TimeSlotDto> findAll() {
        logger.info("Getting all time slots");
        return timeSlotMapper.toDtoList(timeSlotRepository.findAll());
    }

    public TimeSlotDto create(@NotNull TimeSlotDto timeSlotDto) {
        logger.info("Creating time slot {}", timeSlotDto);
        TimeSlot timeSlot = timeSlotMapper.toEntity(timeSlotDto);
        return timeSlotMapper.toDto(timeSlotRepository.save(timeSlot));
    }

    public TimeSlotDto update(@NotNull Long id, @NotNull TimeSlotDto timeSlotDto) {
        logger.info("Updating time slot {}", timeSlotDto);
        if (!timeSlotRepository.existsById(id)) {
            throw new ResourceNotFoundException(String.format("Time slot with ID %d not found", id));
        }
        TimeSlot timeSlot = timeSlotMapper.toEntity(timeSlotDto);
        return timeSlotMapper.toDto(timeSlotRepository.save(timeSlot));
    }

    @Transactional
    public void remove(@NotNull Long id) {
        logger.info("Removing time slot with ID {}", id);
        timeSlotRepository.deleteById(id);
    }
}
