package ua.foxminded.university_cms.service;

import ua.foxminded.university_cms.repository.RepositoryException;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;

public interface Schedulable {

    Schedule getSchedule(User user) throws RepositoryException;
}
