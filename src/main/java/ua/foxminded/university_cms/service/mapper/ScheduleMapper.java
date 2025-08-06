package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.time.DayOfWeek;
import java.time.Month;
import java.util.List;

@Component
public class ScheduleMapper implements EntityDtoMapper<Schedule, ScheduleDto> {

    TimeSlotMapper timeSlotMapper;

    @Override
    public ScheduleDto toDto(Schedule entity) {
        return ScheduleDto.builder()
                .id(entity.getId())
                .ownerId(entity.getOwner().getId())
                .timeSlots(timeSlotMapper.toDtoList(entity.getTimeSlots()))
                .build();
    }

    @Override
    public Schedule toEntity(ScheduleDto dto) {

        User owner = new Student();
        owner.setId(dto.ownerId());

        return new Schedule(
                dto.id(),
                owner,
                Month.of(dto.month()),
                dto.dayOfMonth(),
                DayOfWeek.valueOf(dto.dayOfWeek()),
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
