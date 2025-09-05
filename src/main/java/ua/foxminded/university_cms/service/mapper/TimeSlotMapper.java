package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimeSlotMapper {

    @Mapping(target = "schedule.id", source = "scheduleId")
    TimeSlot toEntity(TimeSlotDto dto);

    @Mapping(target = "scheduleId", source = "schedule.id")
    TimeSlotDto toDto(TimeSlot entity);

    List<TimeSlotDto> toDtoList(@NotNull List<TimeSlot> timeSlots);

    List<TimeSlot> toEntityList(@NotNull List<TimeSlotDto> timeSlots);
}
