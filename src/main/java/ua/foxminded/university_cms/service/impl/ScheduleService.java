package ua.foxminded.university_cms.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService implements Schedulable, ScheduleManager {

    private static final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

    ScheduleRepository scheduleRepository;
    ScheduleMapper scheduleMapper;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleMapper scheduleMapper) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
    }

    @Override
    public ScheduleDto findDailySchedule(Long ownerId) {
        logger.info("Getting schedule for owner {}", ownerId);
        Optional<Schedule> schedule = scheduleRepository.findDailySchedule(ownerId);
        return schedule.map(scheduleMapper::toDto).orElse(ScheduleDto.builder().build());
    }

    @Override
    public List<ScheduleDto> findMonthlySchedule(Long ownerId) {
        logger.info("Getting monthly schedule for owner {}", ownerId);
        Optional<List<Schedule>> schedules = scheduleRepository.findMonthlySchedule(ownerId);
        return schedules.map(scheduleMapper::toDtoList).orElseGet(List::of);
    }

    @Override
    public ScheduleDto save(ScheduleDto scheduleDto) {
        logger.info("Saving schedule for owner {}", scheduleDto.ownerId());
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        scheduleRepository.save(schedule);
        return scheduleDto;
    }

    @Override
    public void remove(Long id) {
        logger.info("Removing schedule for owner {}", id);
        scheduleRepository.deleteById(id);
    }
}
