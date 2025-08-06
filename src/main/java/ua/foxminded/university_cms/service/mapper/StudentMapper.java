package ua.foxminded.university_cms.service.mapper;

import org.springframework.stereotype.Component;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class StudentMapper implements UserMapper<Student, StudentDto> {

    @Override
    public StudentDto toDto(Student student) {
        Set<Long> courseIds = student.getCourses().stream()
                .map(Course::getId)
                .collect(Collectors.toSet());

        return fillUserDto(student, StudentDto.builder())
                .major(student.getMajor())
                .year(student.getYear())
                .scheduleId(student.getSchedule() != null ? student.getSchedule().getId() : null)
                .courses(courseIds)
                .build();
    }

    @Override
    public Student toEntity(StudentDto dto) {
        Student student = (Student) fillUserEntity(dto);
        Schedule schedule = new Schedule();
        schedule.setId(dto.getScheduleId());
        student.setSchedule(schedule);

        student.setMajor(dto.getMajor());
        student.setYear(dto.getYear());

        Set<Course> courses = dto.getCourses() != null
                ? dto.getCourses().stream()
                .map(id -> {
                    Course course = new Course();
                    course.setId(id);
                    return course;
                })
                .collect(Collectors.toSet())
                : Set.of();
        student.setCourses(courses);

        return student;
    }
}
