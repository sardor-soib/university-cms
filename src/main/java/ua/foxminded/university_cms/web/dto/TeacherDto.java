package ua.foxminded.university_cms.web.dto;

import java.util.Set;

public record TeacherDto(
        Long id,
        String fullName,
        String alias,
        String email,
        String password,
        String role,
        Set<Long> courses,
        Long scheduleId
) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends BaseUserDtoBuilder<Builder> {

        private Set<Long> courses;
        private Long scheduleId;

        public Builder courses(Set<Long> courses) {
            this.courses = courses;
            return this;
        }

        public Builder scheduleId(Long scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        public TeacherDto build() {
            return new TeacherDto(id, fullName, alias, email, password, role, courses, scheduleId);
        }
    }
}
