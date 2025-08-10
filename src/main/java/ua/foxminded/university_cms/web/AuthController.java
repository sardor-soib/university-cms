package ua.foxminded.university_cms.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    
    @GetMapping("/login.html")
    public String login() {
        return "login";
    }
}