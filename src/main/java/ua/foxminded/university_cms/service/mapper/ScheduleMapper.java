package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TimeSlotMapper.class})
public interface ScheduleMapper {

    @Mapping(source = "owner.id", target = "ownerId")
    ScheduleDto toDto(@NotNull Schedule schedule);

    @Mapping(source = "ownerId", target = "owner.id")
    Schedule toEntity(@NotNull ScheduleDto dto);

    List<ScheduleDto> toDtoList(@NotNull List<Schedule> schedules);

    List<Schedule> toEntityList(@NotNull List<ScheduleDto> dtos);
}
