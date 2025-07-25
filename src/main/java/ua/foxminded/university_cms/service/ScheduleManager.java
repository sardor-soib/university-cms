package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;

public interface ScheduleManager {

    Schedule getSchedule(User user) throws RepositoryException;

    void addSchedule(Schedule schedule) throws RepositoryException;

    void removeSchedule(Schedule schedule) throws RepositoryException;

    void updateSchedule(Schedule schedule) throws RepositoryException;
}