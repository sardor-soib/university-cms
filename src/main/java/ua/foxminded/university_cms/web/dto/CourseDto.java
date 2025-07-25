package ua.foxminded.university_cms.web.dto;

import ua.foxminded.university_cms.repository.entity.Student;

import java.util.List;

public record CourseDto(
        Long id,
        String name,
        String description,
        List<Student> students
) {
    public CourseDto() {
        this(null, null, null, null);
    }

    public static CourseDto.Builder builder() {
        return new CourseDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String name;
        private String description;
        private List<Student> students;

        public CourseDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public CourseDto.Builder name(String name) {
            this.name = name;
            return this;
        }

        public CourseDto.Builder description(String description) {
            this.description = description;
            return this;
        }

        public CourseDto.Builder students(List<Student> students) {
            this.students = students;
            return this;
        }

        public CourseDto build() {
            return new CourseDto(id, name, description, students);
        }
    }
}
