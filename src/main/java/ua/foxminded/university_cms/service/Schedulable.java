package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public interface Schedulable {

    ScheduleDto findDailySchedule(@NotNull Long ownerId, @NotNull Integer dayOfMonth);

    List<ScheduleDto> findMonthlySchedule(@NotNull Long ownerId, @NotNull Integer month);
}
