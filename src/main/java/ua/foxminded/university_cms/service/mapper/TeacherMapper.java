package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.TeacherDto;

public class TeacherMapper implements EntityDtoMapper<Teacher, TeacherDto> {

    @Override
    public TeacherDto toDto(Teacher teacher) {
        return TeacherDto.builder()
                .id(teacher.getId())
                .firstName(teacher.getFirstName())
                .lastName(teacher.getLastName())
                .alias(teacher.getAlias())
                .email(teacher.getEmail())
                .password(teacher.getPassword())
                .role(teacher.getRole().name())
                .scheduleId(teacher.getScheduleId())
                .courses(teacher.getTeachingCourses())
                .build();
    }

    @Override
    public Teacher toEntity(TeacherDto dto) {
        Teacher teacher = new Teacher();
        teacher.setId(dto.getId());
        teacher.setFirstName(dto.getFirstName());
        teacher.setLastName(dto.getLastName());
        teacher.setAlias(dto.getAlias());
        teacher.setEmail(dto.getEmail());
        teacher.setPassword(dto.getPassword());
        teacher.setRole(Role.valueOf(dto.getRole()));
        teacher.setSchedule(teacher.getScheduleId());
        teacher.setTeachingCourses(dto.getCourses());
        return teacher;
    }
}
