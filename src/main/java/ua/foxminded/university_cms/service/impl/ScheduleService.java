package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.exception.ServiceException;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService implements Schedulable, ScheduleManager {

    private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

    ScheduleRepository scheduleRepository;
    ScheduleMapper scheduleMapper;
    TimeSlotManager timeSlotService;
    TimeSlotMapper timeSlotMapper;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleMapper scheduleMapper, TimeSlotManager timeSlotService, TimeSlotMapper timeSlotMapper) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
        this.timeSlotService = timeSlotService;
        this.timeSlotMapper = timeSlotMapper;
    }

    @Override
    public boolean isExists(@NotNull Long id) {
        logger.info("Checking if schedule exists for owner {}", id);
        return scheduleRepository.existsById(id);
    }

    @Override
    public ScheduleDto create(@NotNull ScheduleDto scheduleDto, @NotNull List<TimeSlotDto> timeSlots)  {
        logger.info("Creating schedule for owner {}", scheduleDto.ownerId());
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        Schedule savedSchedule = scheduleRepository.save(schedule);

        timeSlots.forEach(timeSlotDto -> {
            if (timeSlotDto.id() == null) {
                timeSlotService.create(timeSlotDto);
            } else {
                timeSlotService.update(timeSlotDto.id(), timeSlotDto);
            }
        });
        return scheduleMapper.toDto(savedSchedule);
    }

    @Override
    public ScheduleDto findById(@NotNull Long id) {
        logger.info("Getting schedule by id {}", id);
        Optional<Schedule> schedule = scheduleRepository.findById(id);
        return schedule.map(scheduleMapper::toDto).orElse(ScheduleDto.builder().build());
    }

    @Override
    public List<ScheduleDto> findByOwnerId(@NotNull Long ownerId) {
        logger.info("Getting schedules for owner {}", ownerId);
        Optional<List<Schedule>> schedules = scheduleRepository.findByOwnerId(ownerId);
        return schedules.map(scheduleMapper::toDtoList).orElseGet(List::of);
    }

    @Override
    public ScheduleDto findScheduleForDay(@NotNull Long ownerId, @NotNull String localDate) throws ServiceException {
        try {
            logger.info("Getting schedule for owner {}, date {}", ownerId, localDate);
            Optional<Schedule> schedule = scheduleRepository.findByOwnerAndDate(ownerId, LocalDate.parse(localDate));
            return schedule.map(scheduleMapper::toDto).orElse(ScheduleDto.builder().build());
        } catch (SQLException e) {
            throw new ServiceException("Failed to fetch schedule for owner %d on date %s".formatted(ownerId, localDate), e);
        }
    }

    @Override
    public List<ScheduleDto> findScheduleForMonth(
            @NotNull Long ownerId,
            @NotNull String startDate,
            @NotNull String endDate) throws ServiceException {
        try {
            logger.info("Getting monthly schedule for owner {}, between dates {} and {}", ownerId, startDate, endDate);
            List<Schedule> schedules = scheduleRepository
                    .findByOwnerAndMonth(ownerId, LocalDate.parse(startDate), LocalDate.parse(endDate));
            return scheduleMapper.toDtoList(schedules);
        } catch (SQLException e) {
            throw new ServiceException("Failed to fetch monthly schedule for owner %d between dates %s and %s"
                    .formatted(ownerId, startDate, endDate), e);
        }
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
        schedule.setId(id);
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return scheduleMapper.toDto(savedSchedule);
    }

    @Override
    public void remove(@NotNull Long id) {
        logger.info("Removing schedule for owner {}", id);
        scheduleRepository.deleteById(id);
    }

    @Override
    public void addTimeslotToSchedule(Long timeslotId, Long scheduleId) {
        logger.info("Adding timeslot {} to schedule {}", timeslotId, scheduleId);
        
        // Fetch actual entities from database (not from DTO)
        TimeSlot timeslot = timeSlotMapper.toEntity(timeSlotService.findById(timeslotId));
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow();

        // Initialize collections if null
        if (schedule.getTimeSlots() == null) {
            schedule.setTimeSlots(new ArrayList<>());
        }
        if (timeslot.getSchedules() == null) {
            timeslot.setSchedules(new ArrayList<>());
        }

        // Add to both sides of the relationship
        schedule.getTimeSlots().add(timeslot);
        timeslot.getSchedules().add(schedule);
        
        // Save the owning side
        scheduleRepository.save(schedule);
        
        logger.info("Successfully added timeslot {} to schedule {}", timeslotId, scheduleId);
    }
}
