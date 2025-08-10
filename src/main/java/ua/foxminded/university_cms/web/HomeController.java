package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ua.foxminded.university_cms.service.impl.AdminService;
import ua.foxminded.university_cms.service.impl.StudentService;
import ua.foxminded.university_cms.service.impl.TeacherService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.Principal;

@Controller
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    private final AdminService adminService;
    private final StudentService studentService;
    private final TeacherService teacherService;

    @Autowired
    public HomeController(AdminService adminService, StudentService studentService, TeacherService teacherService) {
        this.adminService = adminService;
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    @GetMapping("/")
    public String home(Principal principal) {
        if (principal != null) {
            return "redirect:/homepage.html";
        }
        return "welcome";
    }
    
    @GetMapping("/welcome.html")
    public String welcome() {
        return "welcome";
    }

    @GetMapping("/homepage.html")
    public String homepage() {
        return "homepage";
    }
}