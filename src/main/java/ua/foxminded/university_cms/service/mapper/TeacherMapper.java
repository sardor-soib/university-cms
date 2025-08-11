package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface TeacherMapper extends UserMapper<Teacher, TeacherDto> {

    @Mapping(target = "scheduleId", source = "schedule.id")
    @Mapping(target = "courses", ignore = true) // Assuming courses are handled separately
    @Mapping(target = "password", ignore = true)
    TeacherDto toDto(Teacher teacher);

    @Mapping(target = "schedule", source = "scheduleId")
    @Mapping(target = "courses", ignore = true)
        // Assuming courses are handled separately
    Teacher toEntity(TeacherDto teacherDto);

    @Override
    List<TeacherDto> toDtoList(List<Teacher> teachers);

    @Override
    List<Teacher> toEntityList(List<TeacherDto> teacherDtos);

    default Schedule mapSchedule(Long scheduleId) {
        if (scheduleId == null) {
            return null;
        }
        Schedule schedule = new Schedule();
        schedule.setId(scheduleId);
        return schedule;
    }

    default Group mapGroup(Long groupId) {
        if (groupId == null) {
            return null;
        }
        Group group = new Group();
        group.setId(groupId);
        return group;
    }
}
