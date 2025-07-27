package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

public interface ScheduleManager {

    Schedule getSchedule(Long userId) throws RepositoryException;

    ScheduleDto addSchedule(ScheduleDto scheduleDto) throws RepositoryException;

    void removeSchedule(ScheduleDto scheduleDto) throws RepositoryException;

    void updateSchedule(ScheduleDto scheduleDto) throws RepositoryException;
}