package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.foxminded.university_cms.service.impl.UserService;
import ua.foxminded.university_cms.web.dto.UserDto;

@RestController
@RequestMapping("/api/users")
public class UserSearchController {

    private final UserService userService;

    @Autowired
    public UserSearchController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/admin/search/alias/{alias}")
    public UserDto findAdminByAlias(@PathVariable String alias) {
        try {
            return userService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }

    @GetMapping("/student/search/alias/{alias}")
    public UserDto findStudentByAlias(@PathVariable String alias) {
        try {
            return userService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }

    @GetMapping("/teacher/search/alias/{alias}")
    public UserDto findTeacherByAlias(@PathVariable String alias) {
        try {
            return userService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }

    // Unified search endpoint using single UserDto
    @GetMapping("/search/alias/{alias}")
    public UserDto findUserByAlias(@PathVariable String alias) {
        try {
            return userService.findByAlias(alias);
        } catch (RuntimeException e) {
            return null;
        }
    }
}
