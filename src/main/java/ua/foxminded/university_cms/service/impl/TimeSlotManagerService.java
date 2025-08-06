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
    public TimeSlotDto findById(Long id) {
        logger.info("Getting time slot by ID {}", id);
        return timeSlotRepository.findById(id)
                .map(timeSlotMapper::toDto).orElse(TimeSlotDto.builder().build());
    }

    @Override
    public List<TimeSlotDto> findByScheduleId(Long scheduleId) {
        logger.info("Getting time slots for schedule ID {}", scheduleId);
        Optional<List<TimeSlot>> timeSlots = timeSlotRepository.findByScheduleId(scheduleId);
        return timeSlots.map(timeSlotMapper::toDtoList).orElseGet(List::of);
    }

    @Override
    public List<TimeSlotDto> findAll() {
        logger.info("Getting all time slots");
        return timeSlotMapper.toDtoList(timeSlotRepository.findAll());
    }

    public TimeSlotDto create(TimeSlotDto timeSlotDto) {
        logger.info("Creating time slot {}", timeSlotDto);
        TimeSlot timeSlot = timeSlotMapper.toEntity(timeSlotDto);
        return timeSlotMapper.toDto(timeSlotRepository.save(timeSlot));
    }

    public TimeSlotDto update(Long id, TimeSlotDto timeSlotDto) {
        logger.info("Updating time slot {}", timeSlotDto);
        if (!timeSlotRepository.existsById(id)) {
            throw new IllegalArgumentException(String.format("Time slot with ID %d not found", id));
        }
        TimeSlot timeSlot = timeSlotMapper.toEntity(timeSlotDto);
        return timeSlotMapper.toDto(timeSlotRepository.save(timeSlot));
    }

    public void remove(Long id) {
        logger.info("Removing time slot with ID {}", id);
        timeSlotRepository.deleteById(id);
    }
}
