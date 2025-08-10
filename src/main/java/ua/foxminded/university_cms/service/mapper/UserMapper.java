package ua.foxminded.university_cms.service.mapper;

import org.mapstruct.Mapper;
import ua.foxminded.university_cms.repository.entity.Admin;
import ua.foxminded.university_cms.repository.entity.Course;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.Teacher;
import ua.foxminded.university_cms.web.dto.AdminDto;
import ua.foxminded.university_cms.web.dto.StudentDto;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    // Admin mappings
    AdminDto toDto(Admin admin);
    Admin toEntity(AdminDto dto);
    List<AdminDto> toAdminDtoList(List<Admin> admins);
    
    // Student mappings
    StudentDto toDto(Student student);
    Student toEntity(StudentDto dto);
    List<StudentDto> toStudentDtoList(List<Student> students);
    
    // Teacher mappings
    TeacherDto toDto(Teacher teacher);
    Teacher toEntity(TeacherDto dto);
    List<TeacherDto> toTeacherDtoList(List<Teacher> teachers);

    // Course mapping methods
    default Set<Long> map(Set<Course> courses) {
        return courses != null ? courses.stream()
                .map(Course::getId)
                .collect(Collectors.toSet()) : null;
    }

    default Set<Course> mapIds(Set<Long> ids) {
        return ids != null ? ids.stream()
                .map(id -> {
                    Course course = new Course();
                    course.setId(id);
                    return course;
                })
                .collect(Collectors.toSet()) : null;
    }
}
