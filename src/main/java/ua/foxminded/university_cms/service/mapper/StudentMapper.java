package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.web.dto.StudentDto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface StudentMapper extends UserMapper<Student, StudentDto> {

    @Mapping(target = "scheduleId", source = "schedule.id")
    @Mapping(target = "groupId", source = "group.id")
    StudentDto toDto(Student student);

    @Mapping(target = "schedule", source = "scheduleId")
    @Mapping(target = "group", source = "groupId")
    Student toEntity(StudentDto studentDto);

    @Override
    List<StudentDto> toDtoList(List<Student> students);

    @Override
    List<Student> toEntityList(List<StudentDto> studentDtos);

    // MapStruct helpers for courses <-> ids
    default Set<Long> mapCourseSetToIdSet(Set<Course> courses) {
        if (courses == null) {
            return new HashSet<>();
        }
        return courses.stream()
                .map(Course::getId)
                .collect(Collectors.toSet());
    }

    default Set<Course> mapIdSetToCourseSet(Set<Long> courseIds) {
        if (courseIds == null) {
            return new HashSet<>();
        }
        return courseIds.stream()
                .map(id -> {
                    Course course = new Course();
                    course.setId(id);
                    return course;
                })
                .collect(Collectors.toSet());
    }

    default Schedule mapSchedule(Long scheduleId) {
        if (scheduleId == null) {
            return new Schedule();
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
