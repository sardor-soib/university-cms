package ua.foxminded.university_cms.web.dto;

import java.util.Set;

public class StudentDto extends UserDto {

    private String major;
    private Integer year;
    private Long scheduleId;
    private Set<Long> courses;

    public static Builder builder() {
        return new StudentDto.Builder();
    }

    public String getMajor() {
        return major;
    }

    public Integer getYear() {
        return year;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public Set<Long> getCourses() {
        return courses;
    }

    public static class Builder extends UserDto.Builder<Builder> {

        private String major;
        private Integer year;
        private Long scheduleId;
        private Set<Long> courses;

        public Builder major(String major) {
            this.major = major;
            return this;
        }

        public Builder year(Integer year) {
            this.year = year;
            return this;
        }

        public Builder scheduleId(Long id) {
            this.scheduleId = id;
            return this;
        }

        public Builder courses(Set<Long> courses) {
            this.courses = courses;
            return this;
        }

        @Override
        public StudentDto build() {
            StudentDto dto = new StudentDto();
            dto.id = this.id;
            dto.firstName = this.firstName;
            dto.lastName = this.lastName;
            dto.alias = this.alias;
            dto.email = this.email;
            dto.password = this.password;
            dto.role = this.role;
            dto.major = major;
            dto.year = year;
            dto.scheduleId = scheduleId;
            dto.courses = courses;
            return dto;
        }
    }
}