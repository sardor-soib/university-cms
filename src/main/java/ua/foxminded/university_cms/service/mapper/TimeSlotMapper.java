package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.entity.TimeSlot;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.TimeSlotDto;

import java.util.List;

public class TimeSlotMapper implements EntityDtoMapper<TimeSlot, TimeSlotDto> {


    @Override
    public TimeSlotDto toDto(TimeSlot entity) {
        return TimeSlotDto.builder()
                .id(entity.getId())
                .startTime(entity.getStartTime())
                .endTime(entity.getEndTime())
                .build();
    }

    @Override
    public TimeSlot toEntity(TimeSlotDto dto) {
        return null;
    }

    @Override
    public List<TimeSlotDto> toDtoList(List<TimeSlot> entities) {
        return EntityDtoMapper.super.toDtoList(entities);
    }

    @Override
    public List<TimeSlot> toEntityList(List<TimeSlotDto> dtos) {
        return EntityDtoMapper.super.toEntityList(dtos);
    }
}
