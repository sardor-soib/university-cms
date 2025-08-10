package ua.foxminded.university_cms.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import ua.foxminded.university_cms.service.impl.AdminService;
import ua.foxminded.university_cms.service.impl.StudentService;
import ua.foxminded.university_cms.service.impl.TeacherService;

import java.security.Principal;

@ControllerAdvice
public class GlobalControllerAdvice {

    private static final Logger logger = LoggerFactory.getLogger(GlobalControllerAdvice.class);

    private final AdminService adminService;
    private final StudentService studentService;
    private final TeacherService teacherService;

    @Autowired
    public GlobalControllerAdvice(AdminService adminService, StudentService studentService, TeacherService teacherService) {
        this.adminService = adminService;
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    @ModelAttribute
    public void addUserAttributes(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("username", principal.getName());

            // Handle master admin profile
            if ("admin".equals(principal.getName())) {
                model.addAttribute("userRole", "Administrator");
                return;
            }

            Object userDto = null;
            String userRole = null;
            
            try {
                userDto = adminService.findByAlias(principal.getName());
                userRole = "Administrator";
            } catch (RuntimeException e) {
                try {
                    userDto = studentService.findByAlias(principal.getName());
                    userRole = "Student";
                } catch (RuntimeException e2) {
                    try {
                        userDto = teacherService.findByAlias(principal.getName());
                        userRole = "Teacher";
                    } catch (RuntimeException e3) {
                        // User not found in any service
                    }
                }
            }
            
            if (userDto != null) {
                model.addAttribute("user", userDto);
                model.addAttribute("userRole", userRole);
            }
        }
    }
}