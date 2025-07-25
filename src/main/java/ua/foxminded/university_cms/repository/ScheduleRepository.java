package ua.foxminded.university_cms.repository;

import ua.foxminded.university_cms.repository.entity.Schedule;

import java.sql.SQLException;

public interface ScheduleRepository {

    Schedule findByOwnerId(Long ownerId) throws SQLException;

    void save(Schedule schedule) throws SQLException;

    void delete(Schedule schedule) throws SQLException;

    void update(Schedule schedule) throws SQLException;
}
