package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.entity.Schedule;

public interface Schedulable {

    Schedule getSchedule(Long userId) throws RepositoryException;
}
