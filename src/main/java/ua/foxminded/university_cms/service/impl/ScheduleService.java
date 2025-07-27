package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;
import ua.foxminded.university_cms.service.mapper.ScheduleMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

public class ScheduleService implements Schedulable, ScheduleManager {

    ScheduleRepository scheduleRepository;
    ScheduleMapper scheduleMapper;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleMapper scheduleMapper) {
        this.scheduleRepository = scheduleRepository;
        this.scheduleMapper = scheduleMapper;
    }

    @Override
    public Schedule getSchedule(Long userId) throws RepositoryException {
        try {
            return scheduleRepository.findByOwnerId(userId);
        } catch (Exception e) {
            throw new RepositoryException(String
                    .format("Error retrieving schedule for user with ID: %d", userId), e);
        }

    }

    @Override
    public ScheduleDto addSchedule(ScheduleDto scheduleDto) throws RepositoryException {
        try {
            Schedule schedule = scheduleMapper.toEntity(scheduleDto);
            scheduleRepository.save(schedule);
            return scheduleDto;
        } catch (Exception e) {
            throw new RepositoryException(String
                    .format("Error saving schedule for owner with ID: %d", scheduleDto.ownerId()), e);
        }
    }

    @Override
    public void removeSchedule(ScheduleDto scheduleDto) throws RepositoryException {
        try {
            Schedule schedule = scheduleMapper.toEntity(scheduleDto);
            scheduleRepository.delete(schedule);
        } catch (Exception e) {
            throw new RepositoryException(String
                    .format("Error deleting schedule for owner with ID: %d", scheduleDto.ownerId()), e);
        }

    }

    @Override
    public void updateSchedule(ScheduleDto scheduleDto) throws RepositoryException {
        try {
            Schedule schedule = scheduleMapper.toEntity(scheduleDto);
            scheduleRepository.update(schedule);
        } catch (Exception e) {
            throw new RepositoryException(String
                    .format("Error updating schedule for owner with ID: %d", scheduleDto.ownerId()), e);
        }
    }
}
