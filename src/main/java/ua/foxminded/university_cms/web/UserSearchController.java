package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.foxminded.university_cms.service.impl.AdminService;
import ua.foxminded.university_cms.service.impl.StudentService;
import ua.foxminded.university_cms.service.impl.TeacherService;
import ua.foxminded.university_cms.web.dto.AdminDto;
import ua.foxminded.university_cms.web.dto.StudentDto;
import ua.foxminded.university_cms.web.dto.TeacherDto;

@RestController
@RequestMapping("/api/users")
public class UserSearchController {

    private final AdminService adminService;
    private final StudentService studentService;
    private final TeacherService teacherService;

    @Autowired
    public UserSearchController(AdminService adminService, StudentService studentService, TeacherService teacherService) {
        this.adminService = adminService;
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    @GetMapping("/admin/search/alias/{alias}")
    public AdminDto findAdminByAlias(@PathVariable String alias) {
        try {
            return adminService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }

    @GetMapping("/student/search/alias/{alias}")
    public StudentDto findStudentByAlias(@PathVariable String alias) {
        try {
            return studentService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }

    @GetMapping("/teacher/search/alias/{alias}")
    public TeacherDto findTeacherByAlias(@PathVariable String alias) {
        try {
            return teacherService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }
}
