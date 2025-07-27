package ua.foxminded.university_cms.web.dto;

import java.util.Set;

public class TeacherDto extends UserDto {

    private Set<Long> courses;

    private Long scheduleId;

    public static TeacherDto.Builder builder() {
        return new TeacherDto.Builder();
    }

    public Set<Long> getCourses() {
        return courses;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public static class Builder extends UserDto.Builder<Builder> {

        Set<Long> courses;
        Long scheduleId;

        public Builder courses(Set<Long> courses) {
            this.courses = courses;
            return this;
        }

        public Builder scheduleId(Long scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        public TeacherDto build() {
            TeacherDto dto = new TeacherDto();
            dto.id = this.id;
            dto.firstName = this.firstName;
            dto.lastName = this.lastName;
            dto.alias = this.alias;
            dto.email = this.email;
            dto.password = this.password;
            dto.role = this.role;
            dto.courses = this.courses;
            dto.scheduleId = scheduleId;
            return dto;
        }
    }
}
