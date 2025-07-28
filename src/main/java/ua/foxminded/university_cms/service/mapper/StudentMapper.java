package ua.foxminded.university_cms.service.mapper;

import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.repository.entity.Student;
import ua.foxminded.university_cms.repository.entity.User;
import ua.foxminded.university_cms.service.EntityDtoMapper;
import ua.foxminded.university_cms.web.dto.StudentDto;
import ua.foxminded.university_cms.web.dto.UserDto;

public class StudentMapper extends UserMapper implements EntityDtoMapper<Student, StudentDto> {

    @Override
    public StudentDto toDto(Student student) {
        return fillUserDto(student, StudentDto.builder())
                .major(student.getMajor())
                .year(student.getYear())
                .scheduleId(student.getScheduleID())
                .courses(student.getCourses())
                .build();
    }

    @Override
    public Student toEntity(StudentDto dto) {
        Student student = (Student) fillUserEntity(dto);
        student.setMajor(dto.getMajor());
        student.setYear(dto.getYear());
        student.setSchedule(student.getScheduleID());
        student.setCourses(dto.getCourses());
        return student;
    }
}
