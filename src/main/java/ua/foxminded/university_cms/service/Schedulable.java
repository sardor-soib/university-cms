package ua.foxminded.university_cms.service;

import jakarta.validation.constraints.NotNull;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.time.YearMonth;
import java.util.List;

public interface Schedulable {

    List<ScheduleDto> findByFilter(Long userId, String viewType, String date);

    ScheduleDto findByOwnerAndDay(@NotNull Long ownerId, @NotNull String localDate);

    List<ScheduleDto> findByOwnerAndMonth(@NotNull Long ownerId, @NotNull @NotNull YearMonth yearMonth);
}
