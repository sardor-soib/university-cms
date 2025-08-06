package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.foxminded.university_cms.service.impl.AdminService;
import ua.foxminded.university_cms.service.impl.StudentService;
import ua.foxminded.university_cms.service.impl.TeacherService;
import ua.foxminded.university_cms.web.dto.UserDto;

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

    @GetMapping("/search/alias/{alias}")
    public UserDto findByAlias(@PathVariable String alias) {
        UserDto user = adminService.findByAlias(alias);
        if (user.getId() != null) return user;

        user = studentService.findByAlias(alias);
        if (user.getId() != null) return user;

        return teacherService.findByAlias(alias);
    }

    @GetMapping("/search/email/{email}")
    public UserDto findByEmail(@PathVariable String email) {
        UserDto user = adminService.findByEmail(email);
        if (user.getId() != null) return user;

        user = studentService.findByEmail(email);
        if (user.getId() != null) return user;

        return teacherService.findByEmail(email);
    }
}