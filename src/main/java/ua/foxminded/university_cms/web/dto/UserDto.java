package ua.foxminded.university_cms.web.dto;

import java.util.Set;

public record UserDto(
        Long id,
        String fullName,
        String alias,
        String email,
        String password,
        String role,
        String major,
        Integer year,
        Long groupId,
        Long scheduleId,
        Set<Long> courses
) {

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long id;
        private String fullName;
        private String alias;
        private String email;
        private String password;
        private String role;
        private String major;
        private Integer year;
        private Long groupId;
        private Long scheduleId;
        private Set<Long> courses;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder fullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder role(String role) {
            this.role = role;
            return this;
        }

        public Builder major(String major) {
            this.major = major;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Builder groupId(Long groupId) {
            this.groupId = groupId;
            return this;
        }

        public Builder scheduleId(Long scheduleId) {
            this.scheduleId = scheduleId;
            return this;
        }

        public Builder courses(Set<Long> courses) {
            this.courses = courses;
            return this;
        }

        public UserDto build() {
            return new UserDto(id, fullName, alias, email, password, role, major, year, groupId, scheduleId, courses);
        }
    }
}
