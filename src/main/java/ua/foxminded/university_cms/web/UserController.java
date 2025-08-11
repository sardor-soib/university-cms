package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ua.foxminded.university_cms.repository.Role;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.AdminDto;
import ua.foxminded.university_cms.web.dto.StudentDto;
import ua.foxminded.university_cms.web.dto.TeacherDto;

import java.util.List;

@Controller
@RequestMapping("/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserManager<StudentDto> studentService;
    private final UserManager<TeacherDto> teacherService;
    private final UserManager<AdminDto> adminService;

    @Autowired
    public UserController(UserManager<StudentDto> studentService, UserManager<TeacherDto> teacherService, UserManager<AdminDto> adminService) {
        this.studentService = studentService;
        this.teacherService = teacherService;
        this.adminService = adminService;
    }

    /**
     * Display all users from all entities (Admin, Student, Teacher)
     */
    @GetMapping
    public String listAllUsers(Model model) {

        List<AdminDto> admins = adminService.findAll();
        List<StudentDto> students = studentService.findAll();
        List<TeacherDto> teachers = teacherService.findAll();


        model.addAttribute("students", students);
        model.addAttribute("teachers", teachers);
        model.addAttribute("admins", admins);
        model.addAttribute("availableRoles", Role.values());

        return "user/users";
    }
}