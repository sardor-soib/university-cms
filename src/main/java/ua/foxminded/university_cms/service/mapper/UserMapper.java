package ua.foxminded.university_cms.service.mapper;

import jakarta.validation.constraints.NotNull;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Group;
import ua.foxminded.university_cms.repository.entity.Schedule;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface UserMapper {

    @Mapping(target = "scheduleId", source = "schedule.id")
    @Mapping(target = "groupId", source = "group.id")
    @Mapping(target = "courses", source = "courses", qualifiedByName = "coursesToIds")
    UserDto toDto(User user);

    @Mapping(target = "schedule", source = "scheduleId", qualifiedByName = "idToSchedule")
    @Mapping(target = "group", source = "groupId", qualifiedByName = "idToGroup")
    @Mapping(target = "courses", source = "courses", qualifiedByName = "idsToCourses")
    User toEntity(UserDto userDto);

    List<UserDto> toDtoList(@NotNull List<User> users);

    List<User> toEntityList(@NotNull List<UserDto> userDtos);

    @Named("coursesToIds")
    default Set<Long> coursesToIds(Set<Course> courses) {
        if (courses == null) {
            return new HashSet<>();
        }
        return courses.stream()
                .map(Course::getId)
                .collect(Collectors.toSet());
    }

    @Named("idsToCourses")
    default Set<Course> idsToCourses(Set<Long> courseIds) {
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

    @Named("idToSchedule")
    default Schedule idToSchedule(Long scheduleId) {
        if (scheduleId == null) {
            return null;
        }
        Schedule schedule = new Schedule();
        schedule.setId(scheduleId);
        return schedule;
    }

    @Named("idToGroup")
    default Group idToGroup(Long groupId) {
        if (groupId == null) {
            return null;
        }
        Group group = new Group();
        group.setId(groupId);
        return group;
    }
}
