package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TimeSlotMapper {

    @Mapping(target = "scheduleId", source = "schedule.id")
    TimeSlotDto toDto(TimeSlot timeSlot);

    @Mapping(target = "schedule", ignore = true)
    TimeSlot toEntity(TimeSlotDto dto);

    List<TimeSlotDto> toDtoList(List<TimeSlot> timeSlots);

    List<TimeSlot> toEntityList(List<TimeSlotDto> dtos);
}
