package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService implements Schedulable, ScheduleManager {

    private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

    ScheduleRepository scheduleRepository;
    ScheduleMapper scheduleMapper;
    TimeSlotManager timeSlotService;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleMapper scheduleMapper, TimeSlotManager timeSlotService) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
        this.timeSlotService = timeSlotService;
    }

    @Override
    public boolean isExists(@NotNull Long id) {
        logger.info("Checking if schedule exists for owner {}", id);
        return scheduleRepository.existsById(id);
    }

    @Override
    public ScheduleDto create(@NotNull ScheduleDto scheduleDto) {
        logger.info("Creating schedule for owner {}", scheduleDto.ownerId());
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        scheduleRepository.save(schedule);
        return scheduleDto;
    }

    @Override
    public ScheduleDto findDailySchedule(@NotNull Long ownerId, @NotNull Integer dayOfMonth) {
        logger.info("Getting schedule for owner {}", ownerId);
        Optional<Schedule> schedule = scheduleRepository.findByOwnerIdAndDayOfMonth(ownerId, dayOfMonth);
        return schedule.map(scheduleMapper::toDto).orElse(ScheduleDto.builder().build());
    }

    @Override
    public List<ScheduleDto> findMonthlySchedule(@NotNull Long ownerId, @NotNull Integer month) {
        logger.info("Getting monthly schedule for owner {}", ownerId);
        Optional<List<Schedule>> schedules = scheduleRepository.findByOwnerIdAndMonth(ownerId, Month.of(month));
        return schedules.map(scheduleMapper::toDtoList).orElseGet(List::of);
    }

    @Override
    public List<ScheduleDto> findAll() {
        logger.info("Getting all schedules");
        return scheduleMapper.toDtoList(scheduleRepository.findAll());
    }

    @Override
    public ScheduleDto update(@NotNull Long id, @NotNull ScheduleDto scheduleDto) {
        logger.info("Updating schedule for owner {}", scheduleDto.ownerId());
        if (!isExists(id)) {
            throw new ResourceNotFoundException("Schedule not found for owner " + id);
        }
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        scheduleRepository.save(schedule);
        return scheduleDto;
    }

    @Override
    public void remove(@NotNull Long id) {
        logger.info("Removing schedule for owner {}", id);
        scheduleRepository.deleteById(id);
    }
}
