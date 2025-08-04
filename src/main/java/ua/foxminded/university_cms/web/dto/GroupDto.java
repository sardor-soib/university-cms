package ua.foxminded.university_cms.web.dto;

import ua.foxminded.university_cms.repository.entity.Student;

import java.util.List;
import java.util.function.Supplier;

public record GroupDto(
        Long id,
        String name,
        List<Student> students
) {

    public static GroupDto.Builder builder() {
        return new GroupDto.Builder();
    }

    public static class Builder {
        private Long id;
        private String name;
        private List<Student> students;

        public GroupDto.Builder id(Long id) {
            this.id = id;
            return this;
        }

        public GroupDto.Builder name(String name) {
            this.name = name;
            return this;
        }

        public GroupDto.Builder students(List<Student> students) {
            this.students = students;
            return this;
        }

        public GroupDto build() {
            return new GroupDto(id, name, students);
        }
    }
}
