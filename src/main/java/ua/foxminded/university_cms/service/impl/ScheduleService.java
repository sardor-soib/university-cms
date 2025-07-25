package ua.foxminded.university_cms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.ScheduleRepository;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.Schedulable;
import ua.foxminded.university_cms.service.ScheduleManager;

public class ScheduleService implements Schedulable, ScheduleManager {

    ScheduleRepository scheduleRepository;

    @Autowired
    public ScheduleService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public Schedule getSchedule(User user) throws RepositoryException {
        try {
            return scheduleRepository.findByOwnerId(user.getId());
        } catch (Exception e) {
            throw new RepositoryException("Error retrieving schedule for user with ID: " + user.getId(), e);
        }

    }

    @Override
    public void addSchedule(Schedule schedule) throws RepositoryException {
        try {
            scheduleRepository.save(schedule);
        } catch (Exception e) {
            throw new RepositoryException("Error saving schedule for owner with ID: " + schedule.getOwner().getId(), e);
        }

    }

    @Override
    public void removeSchedule(Schedule schedule) throws RepositoryException {
        try {
            scheduleRepository.delete(schedule);
        } catch (Exception e) {
            throw new RepositoryException("Error deleting schedule for owner with ID: " + schedule.getOwner().getId(), e);
        }

    }

    @Override
    public void updateSchedule(Schedule schedule) throws RepositoryException {
        try {
            scheduleRepository.update(schedule);
        } catch (Exception e) {
            throw new RepositoryException("Error updating schedule for owner with ID: " + schedule.getOwner().getId(), e);
        }
    }
}
