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
    public Optional<ScheduleDto> getSchedule(ScheduleDto scheduleDto) {
        logger.trace("Getting schedule for owner {}", scheduleDto.ownerId());
        return scheduleRepository.findByOwnerId(scheduleDto.ownerId()).map(scheduleMapper::toDto);
    }

    @Override
    public ScheduleDto saveSchedule(ScheduleDto scheduleDto) {
        logger.trace("Saving schedule for owner {}", scheduleDto.ownerId());
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        scheduleRepository.save(schedule);
        return scheduleDto;
    }

    @Override
    public void removeSchedule(ScheduleDto scheduleDto) {
        logger.trace("Removing schedule for owner {}", scheduleDto.ownerId());
        Schedule schedule = scheduleMapper.toEntity(scheduleDto);
        scheduleRepository.delete(schedule);
    }
}
