package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public interface Schedulable {

    ScheduleDto findScheduleForDay(@NotNull Long ownerId, @NotNull String localDate);

    List<ScheduleDto> findScheduleForMonth(@NotNull Long ownerId, @NotNull String startDate, @NotNull String endDate);
}
