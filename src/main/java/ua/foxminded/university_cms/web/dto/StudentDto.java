package ua.foxminded.university_cms.web.dto;

import java.util.Set;

public record StudentDto(
        Long id,
        String fullName,
        String alias,
        String email,
        String password,
        String role,
        String major,
        Integer year,
        Long scheduleId,
        Long groupId,
        Set<Long> courses
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends BaseUserDtoBuilder<Builder> {

        private String major;
        private Integer year;
        private Long scheduleId;
        private Long groupId;
        private Set<Long> courses;

        public Builder major(String major) {
            this.major = major;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Builder scheduleId(Long scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        public Builder groupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }

        public Builder courses(Set<Long> courses) {
            this.courses = courses;
            return this;
        }

        public StudentDto build() {
            return new StudentDto(id, fullName, alias, email, password, role, major, year, scheduleId, groupId, courses);
        }
    }
}