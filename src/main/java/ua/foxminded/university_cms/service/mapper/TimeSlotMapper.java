package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimeSlotMapper {

    @Mapping(target = "schedules", source = "scheduleIds", qualifiedByName = "mapScheduleIds")
    TimeSlot toEntity(TimeSlotDto dto);

    @Mapping(target = "scheduleIds", source = "schedules", qualifiedByName = "mapSchedules")
    TimeSlotDto toDto(TimeSlot entity);

    List<TimeSlotDto> toDtoList(@NotNull List<TimeSlot> timeSlots);

    List<TimeSlot> toEntityList(@NotNull List<TimeSlotDto> timeSlots);

    @Named("mapScheduleIds")
    default List<Schedule> mapScheduleIds(List<Long> scheduleIds) {
        return scheduleIds != null ?
                scheduleIds.stream()
                        .map(id -> {
                            Schedule schedule = new Schedule();
                            schedule.setId(id);
                            return schedule;
                        }).toList() : null;
    }

    @Named("mapSchedules")
    default List<Long> mapSchedules(List<Schedule> schedules) {
        return schedules != null ?
                schedules.stream()
                        .map(Schedule::getId).toList() : null;
    }
}
