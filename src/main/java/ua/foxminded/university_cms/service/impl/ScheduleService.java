package ua.foxminded.university_cms.service.impl;

import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.TimeSlotRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.TimeSlotManager;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.service.mapper.TimeSlotMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService implements Schedulable, ScheduleManager {

    private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

    ScheduleRepository scheduleRepository;
    TimeSlotRepository timeSlotRepository;
    ScheduleMapper scheduleMapper;
    TimeSlotManager timeSlotService;
    TimeSlotMapper timeSlotMapper;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository, TimeSlotRepository timeSlotRepository, ScheduleMapper scheduleMapper, TimeSlotManager timeSlotService, TimeSlotMapper timeSlotMapper) {
        this.scheduleRepository = scheduleRepository;
        this.timeSlotRepository = timeSlotRepository;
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
    public ScheduleDto create(@NotNull ScheduleDto scheduleDto, @NotNull List<TimeSlotDto> timeSlots) {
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

    public List<ScheduleDto> findByFilter(Long userId, @NotNull String viewType, @NotNull String date) {
        boolean isMonth = "month".equals(viewType);
        YearMonth yearMonth = YearMonth.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);

        if (userId == null) {
            return isMonth ? findByMonth(yearMonth) : findByDay(date);
        } else {
            return isMonth ? findByOwnerAndMonth(userId, yearMonth) : List.of(findByOwnerAndDay(userId, date));
        }
    }

    @Override
    public List<ScheduleDto> findByOwnerId(@NotNull Long ownerId) {
        logger.info("Getting schedules for owner {}", ownerId);
        List<Schedule> schedules = scheduleRepository.findByOwnerId(ownerId);
        return scheduleMapper.toDtoList(schedules);
    }

    @Override
    public List<ScheduleDto> findByDay(@NotNull String localDate) {
        logger.info("Getting schedules for date {}", localDate);
        List<Schedule> schedules = scheduleRepository.findByLocalDate(LocalDate.parse(localDate));
        return scheduleMapper.toDtoList(schedules);
    }

    @Override
    public ScheduleDto findByOwnerAndDay(@NotNull Long ownerId, @NotNull String localDate) {
        logger.info("Getting schedule for owner {} on date {}", ownerId, localDate);
        Optional<Schedule> schedule = scheduleRepository.findByOwnerIdAndLocalDate(ownerId, LocalDate.parse(localDate));
        return schedule.map(scheduleMapper::toDto).orElse(ScheduleDto.builder().build());
    }

    @Override
    public List<ScheduleDto> findByMonth(@NotNull YearMonth yearMonth) {
        logger.info("Getting schedules for month {}", yearMonth);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        List<Schedule> schedules = scheduleRepository.findByLocalDateBetween(startDate, endDate);
        return scheduleMapper.toDtoList(schedules);
    }

    @Override
    public List<ScheduleDto> findByOwnerAndMonth(@NotNull Long ownerId, @NotNull YearMonth yearMonth) {
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        logger.info("Getting schedules for owner {} between {} and {}", ownerId, startDate, endDate);
        List<Schedule> schedules = scheduleRepository.findByOwnerIdAndLocalDateBetween(ownerId, startDate, endDate);
        return scheduleMapper.toDtoList(schedules);
    }

    @Override
    public List<ScheduleDto> findAll() {
        logger.info("Getting all schedules");
        List<Schedule> schedules = scheduleRepository.findAll();
        return scheduleMapper.toDtoList(schedules);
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
        if (!isExists(id)) {
            throw new ResourceNotFoundException("Schedule not found for owner " + id);
        }
        logger.info("Removing schedule for owner {}", id);
        scheduleRepository.deleteById(id);
    }
}
