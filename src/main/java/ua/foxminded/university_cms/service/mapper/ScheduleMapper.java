package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ObjectFactory;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.web.dto.ScheduleDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TimeSlotMapper.class})
public interface ScheduleMapper {
    
    @Mapping(source = "owner.id", target = "ownerId")
    ScheduleDto toDto(Schedule schedule);
    
    @Mapping(source = "ownerId", target = "owner.id")
    Schedule toEntity(ScheduleDto dto);
    
    List<ScheduleDto> toDtoList(List<Schedule> schedules);
    List<Schedule> toEntityList(List<ScheduleDto> dtos);
    
    @ObjectFactory
    default User createUser(ScheduleDto dto) {
        User user = new Student();
        user.setId(dto.ownerId());
        return user;
    }
}
