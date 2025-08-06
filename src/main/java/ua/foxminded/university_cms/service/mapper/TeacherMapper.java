package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class TeacherMapper implements UserMapper<Teacher, TeacherDto> {

    @Override
    public TeacherDto toDto(Teacher teacher) {
        Set<Long> courseIds = teacher.getCourses().stream()
                .map(Course::getId)
                .collect(Collectors.toSet());

        return fillUserDto(teacher, TeacherDto.builder())
                .scheduleId(teacher.getSchedule() != null ? teacher.getSchedule().getId() : null)
                .courses(courseIds)
                .build();
    }

    @Override
    public Teacher toEntity(TeacherDto dto) {
        Teacher teacher = (Teacher) fillUserEntity(dto);
        Schedule schedule = new Schedule();
        schedule.setId(dto.getScheduleId());
        teacher.setSchedule(schedule);

        Set<Course> courses = dto.getCourses() != null
                ? dto.getCourses().stream()
                .map(id -> {
                    Course course = new Course();
                    course.setId(id);
                    return course;
                })
                .collect(Collectors.toSet())
                : Set.of();
        teacher.setCourses(courses);

        return teacher;
    }
}
