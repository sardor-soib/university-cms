package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

public class ScheduleMapper implements EntityDtoMapper<Schedule, ScheduleDto> {

    TimeSlotMapper timeSlotMapper;

    @Override
    public ScheduleDto toDto(Schedule entity) {
        return ScheduleDto.builder()
                .id(entity.getId())
                .owner(entity.getOwner())
                .timeSlots(timeSlotMapper.toDtoList(entity.getTimeSlots()))
                .build();
    }

    @Override
    public Schedule toEntity(ScheduleDto dto) {
        return new Schedule(
                dto.id(),
                dto.owner(),
                dto.dayfMonth(),
                timeSlotMapper.toEntityList(dto.timeSlots())
        );
    }

    @Override
    public List<ScheduleDto> toDtoList(List<Schedule> entities) {
        return EntityDtoMapper.super.toDtoList(entities);
    }

    @Override
    public List<Schedule> toEntityList(List<ScheduleDto> dtos) {
        return EntityDtoMapper.super.toEntityList(dtos);
    }
}
