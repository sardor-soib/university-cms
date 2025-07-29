package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.web.dto.TeacherDto;

public class TeacherMapper implements UserMapper<Teacher, TeacherDto> {

    @Override
    public TeacherDto toDto(Teacher teacher) {
        return fillUserDto(teacher, TeacherDto.builder())
                .scheduleId(teacher.getScheduleId())
                .courses(teacher.getTeachingCourses())
                .build();
    }

    @Override
    public Teacher toEntity(TeacherDto dto) {
        Teacher teacher = (Teacher) fillUserEntity(dto);
        teacher.setSchedule(teacher.getScheduleId());
        teacher.setTeachingCourses(dto.getCourses());
        return teacher;
    }
}
