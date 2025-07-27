package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.StudentDto;

public class StudentMapper implements EntityDtoMapper<Student, StudentDto> {

    @Override
    public StudentDto toDto(Student student) {
        return StudentDto.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .alias(student.getAlias())
                .email(student.getEmail())
                .password(student.getPassword())
                .role(student.getRole().name())
                .major(student.getMajor())
                .year(student.getYear())
                .scheduleId(student.getScheduleID())
                .courses(student.getCourses())
                .build();
    }

    @Override
    public Student toEntity(StudentDto dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setAlias(dto.getAlias());
        student.setEmail(dto.getEmail());
        student.setPassword(dto.getPassword());
        student.setRole(Role.valueOf(dto.getRole()));
        student.setMajor(dto.getMajor());
        student.setYear(dto.getYear());
        student.setSchedule(student.getScheduleID());
        student.setCourses(dto.getCourses());
        return student;
    }
}
